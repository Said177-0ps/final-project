async function getCart() {

    try {
        const response = await fetch(API_URL + "/api/cart", {
            method: "GET",
            headers: getAuthHeaders()
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        const cart = await response.json();

        return cart;

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function addToCart(productId, quantity) {

    const item = {
        productId: productId,
        quantity: quantity
    };

    try {
        const response = await fetch(API_URL + "/api/cart/items", {
            method: "POST",
            headers: getAuthHeaders(),
            body: JSON.stringify(item)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Product added to cart!");

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function updateCartItem(itemId, quantity) {

    const item = {
        quantity: quantity
    };

    try {
        const response = await fetch(API_URL + "/api/cart/items/" + itemId, {
            method: "PUT",
            headers: getAuthHeaders(),
            body: JSON.stringify(item)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Cart item updated!");

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function removeCartItem(itemId) {

    try {
        const response = await fetch(API_URL + "/api/cart/items/" + itemId, {
            method: "DELETE",
            headers: getAuthHeaders()
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Product removed from cart!");

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function clearCart() {

    try {
        const response = await fetch(API_URL + "/api/cart", {
            method: "DELETE",
            headers: getAuthHeaders()
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Cart cleared!");

    } catch (error) {
        alert("Error: " + error.message);
    }
}