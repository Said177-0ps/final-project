const API_URL = "http://localhost:8080";

function getAccessToken() {
    return localStorage.getItem("accessToken");
}

function saveTokens(accessToken) {
    localStorage.setItem("accessToken", accessToken);
}

async function logout() {

    localStorage.removeItem("accessToken");

    alert("You have successfully logged out!");

    window.location.href = "/login/login.html";

}

function showMessage(elementId, message, success) {
    const element = document.getElementById(elementId);
    element.innerText = message;

    if (success) {
        element.className = "success";
    } else {
        element.className = "Error";
    }
}

function getAuthHeaders() {
    const token = getAccessToken();

    return {
        "Content-Type": "application/json",
        "Authorization": `Bearer ${token}`
    };
}