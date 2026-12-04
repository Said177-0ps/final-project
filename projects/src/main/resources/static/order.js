async function getMyOrders() {

    try {
        const response = await fetch(API_URL + "/api/orders/my", {
            method: "GET",
            headers: getAuthHeaders()
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        return response.json();

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function createOrder() {
    const order = {
        name: document.getElementById("name").value,
        surname: document.getElementById("surname").value,
        email: document.getElementById("email").value,
        phone: document.getElementById("phone").value,
        country: document.getElementById("country").value,
        city: document.getElementById("city").value,
        address: document.getElementById("address").value,
        zipCode: document.getElementById("zipCode").value
    };

    try {
        const response = await fetch(API_URL + "/api/orders/create", {
            method: "POST",
            headers: getAuthHeaders(),
            body: JSON.stringify(order)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        const data = await response.json();

        alert("Order created successfully!");
        return data;

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function getOrderById(orderId) {
    try {
        const response = await fetch(API_URL + "/api/orders/" + orderId, {
            method: "GET",
            headers: getAuthHeaders()
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        return response.json();

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function getAllOrders() {
    try {
        const response = await fetch(API_URL + "/api/orders/all", {
            method: "GET",
            headers: getAuthHeaders()
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        return response.json();

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function updateOrderStatus(orderId, status) {
    try {
        const response = await fetch(
            API_URL + "/api/orders/" + orderId + "/status?status=" + status,
            {
                method: "PUT",
                headers: getAuthHeaders()
            }
        );

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Order status updated!");

    } catch (error) {
        alert("Error: " + error.message);
    }
}