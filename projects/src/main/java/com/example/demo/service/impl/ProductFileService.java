package com.example.demo.service.impl;

import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.exception.ResponseStatusException;
import com.example.demo.model.entity.Product;
import com.example.demo.model.entity.User;
import com.example.demo.model.entity.enums.Role;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;

@Service
public class ProductFileService {
    private static final long MAX_SIZE = 10L * 1024 * 1024;

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final Path uploadDir;

    public ProductFileService(ProductRepository productRepository,
                              UserRepository userRepository,
                              @Value("${app.upload-dir}") String uploadDir) throws IOException {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.uploadDir = Path.of(uploadDir).toAbsolutePath().normalize();

        Files.createDirectories(this.uploadDir);
    }

    public void upload(Long productId,
                       MultipartFile file,
                       Authentication authentication) throws IOException {

        Product product = findProduct(productId);

        String login = authentication.getName();

        User currentUser = userRepository.findByEmail(login)
                .or(() -> userRepository.findByUsername(login))
                .orElseThrow(() -> new RuntimeException("current User Not found"));

        boolean isAdmin = currentUser.getRole() == Role.ADMIN;
        boolean isOwner = product.getSeller() != null
                && product.getSeller().getId().equals(currentUser.getId());

        if (!isAdmin && !isOwner) {
          throw new ResponseStatusException(HttpStatus.FORBIDDEN, "only owner and Admin can add files");
        }

        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Choose correct file");
        }

        if (file.getSize() > MAX_SIZE) {
            throw new ResponseStatusException(HttpStatus.PAYLOAD_TOO_LARGE, "max size is 10MB");
        }

        try (InputStream input = file.getInputStream()) {
           byte[] signature = input.readNBytes(4);
           byte[] expected = "%PDF".getBytes(StandardCharsets.US_ASCII);

            if (!Arrays.equals(signature, expected)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Only PDFs");
            }
        }

        Path target = filePath(productId);
        Path temporary = Files.createTempFile(uploadDir, "upload-", ".tmp");

        try{
            try (InputStream input = file.getInputStream()) {
              Files.copy(
                      input,
                      temporary,
                      StandardCopyOption.REPLACE_EXISTING
              );
            }
            Files.move(
                    temporary,
                    target,
                    StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING
            );
        } finally {
            Files.deleteIfExists(temporary);
        }
    }

    public Resource download(Long productId) throws IOException {
        findProduct(productId);

        Path path = filePath(productId);

        if (!Files.isRegularFile(path)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "for this product files not uploaded yet");
        }
        return new UrlResource(path.toUri());
    }

    private Product findProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("product not Found0!"));
    }

    private Path filePath(Long productId) {
      return uploadDir.resolve(productId + ".pdf");
    }
}
