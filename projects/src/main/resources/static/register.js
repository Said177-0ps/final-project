async function register() {

    const username = document.getElementById("username").value;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    const newUser = {
        username: username,
        email: email,
        password: password,
        role: "USER"
    };

    try {
        const response = await fetch(API_URL + "/api/auth/register", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(newUser)
        });

        const data = await response.text();
        
        if (!response.ok) {
            throw new Error(data);
        }

        alert(data);

    } catch (error) {
        alert("Ошибка: " + error.message);
    }
}