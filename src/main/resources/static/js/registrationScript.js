// Call the init function when the DOM is fully loaded
document.addEventListener("DOMContentLoaded", init);
// Function to clear local storage when the window is closed
function clearLocalStorageOnClose() {
    window.addEventListener("beforeunload", function () {
        // You may clear specific items if needed
        // localStorage.removeItem("username");
        // localStorage.removeItem("isLoggedIn");
    });
}

// Function to initialize the isLoggedIn status
function initializeIsLoggedIn() {
    localStorage.setItem("isLoggedIn", "false");
    console.log(localStorage.getItem("isLoggedIn"));
}

// Function to handle registration form submission
function handleRegistrationFormSubmission(e) {
    e.preventDefault();
    console.log("registering");

    // Get input values
    let username = usernameInput.value;
    let password = passwordInput.value;
    let messageElement = document.getElementById("registerMessage");

    // Simulate a basic registration check (replace with your server-side code)
    // In this example, we assume the registration is always successful
    console.log("registration successful");
    messageElement.textContent = "Registration successful!";
    messageElement.style.color = "green"; // Change the message color to green for success

    // Store the username in local storage to remember the registration
    console.log("storing username");
    localStorage.setItem("username", username);
    localStorage.setItem("isLoggedIn", "true");

    // Hide the registration form and display the welcome message and Logout button
    console.log("hiding registration form");
    registrationFormContainer.style.display = "none";
    welcomeMessage.style.display = "block";
    welcomeMessage.textContent = "Welcome, " + username;
    logoutButton.style.display = "block";
}

// Function to handle logout button click
function handleLogoutButtonClick(e) {
    e.preventDefault(); // Prevent the button from submitting the form
    console.log("logging out");

    // Clear the stored username and set "isLoggedIn" to "false" in local storage
    console.log("removing username");
    localStorage.removeItem("username");
    localStorage.setItem("isLoggedIn", "false"); // Set "isLoggedIn" to "false"

    // Show the registration form and hide the welcome message and Logout button
    console.log("showing registration form");
    registrationFormContainer.style.display = "block";
    welcomeMessage.style.display = "none";
    logoutButton.style.display = "none";

    // Clear the input fields
    console.log("clearing input fields");
    usernameInput.value = "";
    passwordInput.value = "";

    // Clear any previous registration message
    console.log("clearing registration message");
    document.getElementById("registerMessage").textContent = "";
}

// Function to initialize the script
function init() {
    clearLocalStorageOnClose();
    initializeIsLoggedIn();

    // Get DOM elements
    let usernameInput = document.getElementById("username");
    let passwordInput = document.getElementById("password");
    let registrationFormContainer = document.getElementById("registrationFormContainer");
    let welcomeMessage = document.getElementById("welcomeMessage");
    let logoutButton = document.getElementById("logoutButton");

    // Add event listeners
    let registerForm = document.getElementById("registerForm");
    registerForm.addEventListener("submit", handleRegistrationFormSubmission);

    logoutButton.addEventListener("click", handleLogoutButtonClick);
}
