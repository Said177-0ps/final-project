async function login() {

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    const user = {
        username: username,
        password: password
    };


    try {
        const response = await fetch(API_URL + "/api/auth/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(user)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        const data = await response.json();

        saveTokens(data.accessToken);

        alert("Вы успешно вошли!");

    } catch (error) {
        alert("Ошибка: " + error.message);
    }
}