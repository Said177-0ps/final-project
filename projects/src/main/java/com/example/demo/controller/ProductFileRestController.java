package com.example.demo.controller;

import com.example.demo.service.impl.ProductFileService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductFileRestController {
    private final ProductFileService productFileService;

    @PostMapping(value = "/{id}/file", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasAnyRole('SELLER', 'ADMIN')")
    public ResponseEntity<Map<String, String>> upload(
            @PathVariable("id") Long id,
            @RequestParam("file")MultipartFile file,
            Authentication authentication
    ) throws IOException {
      productFileService.upload(id, file, authentication);

      return ResponseEntity.ok(Map.of("message", "File loaded successfully", "download url", "/api/products/" + id + "/file"));
    }

    @GetMapping("/{id}/file")
    @PreAuthorize("hasAnyRole('USER', 'SELLER', 'ADMIN')")
    public ResponseEntity<Resource> download(@PathVariable Long id) throws IOException {
        Resource resource = productFileService.download(id);

        String disposition = ContentDisposition.attachment()
                .filename("product-" + id + ".pdf")
                .build()
                .toString();
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition)
                .header(HttpHeaders.CACHE_CONTROL, "no-store")
                .header("X-Content-Type-Options", "nosniff")
                .body(resource);
    }
}
