async function getCategoryById(categoryId) {
    try {
        const response = await fetch(API_URL + "/api/categories/" + categoryId, {
            method: "GET"
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        return response.json();

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function createCategory() {
    const category = {
        name: document.getElementById("categoryName").value
    };

    try {
        const response = await fetch(API_URL + "/api/categories/create", {
            method: "POST",
            headers: getAuthHeaders(),
            body: JSON.stringify(category)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        const data = await response.json();

        alert("Category created successfully!");

        return data;

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function updateCategory(categoryId) {
    const category = {
        name: document.getElementById("categoryName").value
    };

    try {
        const response = await fetch(API_URL + "/api/categories/" + categoryId, {
            method: "PUT",
            headers: getAuthHeaders(),
            body: JSON.stringify(category)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        const data = await response.json();

        alert("Category updated successfully!");

        return data;

    } catch (error) {
        alert("Error: " + error.message);
    }
}

async function deleteCategory(categoryId) {
    try {
        const response = await fetch(API_URL + "/api/categories/" + categoryId, {
            method: "DELETE",
            headers: getAuthHeaders()
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Category deleted successfully!");

    } catch (error) {
        alert("Error: " + error.message);
    }
}