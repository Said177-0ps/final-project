async function verifyOtp() {

    const email = document.getElementById("email").value;
    const code = document.getElementById("otp").value;

    try {
        const response = await fetch(
            API_URL + "/api/auth/verify-email?email=" + email + "&code=" + code,
            {
                method: "POST"
            }
        );

        const data = await response.text();

        if (!response.ok) {
            throw new Error(data);
        }

        alert(data);

    } catch (error) {
        alert("Ошибка: " + error.message);
    }
}