async function getAllProducts(page = 0, size = 5, sortBy = "price", direction = "asc") {
    try {
        const response = await fetch(
            API_URL + "/api/products/all?page=" + page +
            "&size=" + size +
            "&sortBy=" + sortBy +
            "&direction=" + direction
        );

        if (!response.ok) {
            throw new Error(await response.text());
        }

        return response.json();

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function getProductById(productId) {
    try {
        const response = await fetch(API_URL + "/api/products/" + productId);

        if (!response.ok) {
            throw new Error(await response.text());
        }

        return response.json();

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function filterProducts() {
    const token = getAccessToken();

    if (!token) {
        document.getElementById("filteredProducts").innerHTML = "Please Login First";
        return;
    }

    const brand = document.getElementById("filterBrand").value;
    const model = document.getElementById("filterModel").value;
    const minPrice = document.getElementById("filterMinPrice").value;
    const maxPrice = document.getElementById("filterMaxPrice").value;
    const minRating = document.getElementById("filterMinRating").value;
    const maxRating = document.getElementById("filterMaxRating").value;

    let url = `${API_URL}/api/products/filter?page=0&size=10&sortBy=price&direction=asc`;

    if (brand) {
        url += `&brand=${encodeURIComponent(brand)}`;
    }
    if (model) {
        url += `&model=${encodeURIComponent(model)}`;
    }
    if (minPrice) {
        url += `&minPrice=${minPrice}`;
    }
    if (maxPrice) {
        url += `&maxPrice=${maxPrice}`;
    }
    if (minRating) {
        url += `&minRating=${minRating}`;
    }
    if (maxRating) {
        url += `&maxRating=${maxRating}`;
    }

    try {
        const response = await fetch(url, {
            method: "GET",
            headers: getAuthHeaders()
        });

        if (!response.ok) {
            document.getElementById("filteredProducts").innerHTML = "Cannot Filter Products";
            return;
        }

        const data = await response.json();

        renderProducts(data.content, "filteredProducts");

    } catch (error) {
        document.getElementById("filteredProducts").innerHTML = "Server Error";
        console.error(error);
    }
}

function renderProducts(products, elementId) {
    const container = document.getElementById(elementId);

    container.innerHTML = "";

    products.forEach(product => {
        container.innerHTML += `
            <div class="product-card">
                <img src="${product.imageUrl}" alt="${product.brand} ${product.model}">

                <h3>${product.brand} ${product.model}</h3>

                <p>${product.description}</p>

                <p>Price: ${product.price}</p>

                <p>Amount: ${product.amount}</p>

                <p>Rating: ${product.rating}</p>

                <p>Category ID: ${product.categoryId}</p>

                <p>Seller: ${product.sellerUsername}</p>

                <button onclick="addToCart(${product.id}, 1)">
                    Add to Cart
                </button>
            </div>
        `;
    });
}

async function createProduct() {
    const product = {
        brand: document.getElementById("brand").value,
        model: document.getElementById("model").value,
        description: document.getElementById("description").value,
        price: document.getElementById("price").value,
        amount: document.getElementById("amount").value,
        rating: document.getElementById("rating").value,
        categoryId: document.getElementById("categoryId").value
    };

    try {
        const response = await fetch(API_URL + "/api/products/create", {
            method: "POST",
            headers: getAuthHeaders(),
            body: JSON.stringify(product)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Product created successfully!");

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function updateProduct(productId) {
    const product = {
        brand: document.getElementById("brand").value,
        model: document.getElementById("model").value,
        description: document.getElementById("description").value,
        price: document.getElementById("price").value,
        amount: document.getElementById("amount").value,
        categoryId: document.getElementById("categoryId").value
    };

    try {
        const response = await fetch(API_URL + "/api/products/" + productId, {
            method: "PUT",
            headers: getAuthHeaders(),
            body: JSON.stringify(product)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Product updated successfully!");

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function deleteProduct(productId) {
    try {
        const response = await fetch(API_URL + "/api/products/" + productId, {
            method: "DELETE",
            headers: getAuthHeaders()
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Product deleted successfully!");

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function uploadProductFile(productId) {
    const file = document.getElementById("productFile").files[0];

    if (!file) {
        alert("Please select a file!");
        return;
    }

    const formData = new FormData();
    formData.append("file", file);

    try {
        const response = await fetch(
            API_URL + "/api/products/" + productId + "/file",
            {
                method: "POST",
                headers: {
                    "Authorization": `Bearer ${getAccessToken()}`
                },
                body: formData
            }
        );

        if (!response.ok) {
            throw new Error(await response.text());
        }

        const data = await response.json();

        alert(data.message);

        return data;

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function downloadProductFile(productId) {
    try {
        const response = await fetch(
            API_URL + "/api/products/" + productId + "/file",
            {
                method: "GET",
                headers: getAuthHeaders()
            }
        );

        if (!response.ok) {
            throw new Error(await response.text());
        }

        const blob = await response.blob();

        const url = URL.createObjectURL(blob);

        const link = document.createElement("a");
        link.href = url;
        link.download = "product-" + productId + ".pdf";

        link.click();

        URL.revokeObjectURL(url);

    } catch (error) {
        alert("Error: " + error.message);
    }
}