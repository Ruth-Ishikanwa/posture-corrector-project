document.addEventListener("DOMContentLoaded", function () {
    var usernameInput = document.getElementById("username");
    var passwordInput = document.getElementById("password");
    var loginFormContainer = document.getElementById("loginFormContainer");
    var welcomeMessage = document.getElementById("welcomeMessage");
    var logoutButton = document.getElementById("logoutButton");


    // // Clear the local storage when the window is closed
    // window.addEventListener("beforeunload", function () {
    //     localStorage.clear();
    // });

    // Initialize "isLoggedIn" to "false" when the code is launched
    localStorage.setItem("isLoggedIn", "false");

    // Check if the user is already logged in (using local storage)
    var storedUsername = localStorage.getItem("username");
    if (storedUsername) {
        // Hide the login form and display the welcome message and Logout button
        loginFormContainer.style.display = "none";
        welcomeMessage.style.display = "block";
        welcomeMessage.textContent = "Welcome, " + storedUsername;
        logoutButton.style.display = "block";
    }

    var loginForm = document.getElementById("loginForm"); // Get the form element
    loginForm.addEventListener("submit", function (e) {
        e.preventDefault(); // Prevent the default form submission

        // Get input values
        var username = usernameInput.value;
        var password = passwordInput.value;
        var messageElement = document.getElementById("loginMessage");

        // Simulate a basic login check (replace with your server-side code)
        if ((username === "elle" || username === "Gaëlle") && password === "dookie") {
            messageElement.textContent = "Login successful!";
            messageElement.style.color = "green"; // Change the message color to green for success

            // Store the username in local storage to remember the login
            localStorage.setItem("username", username);
            localStorage.setItem("isLoggedIn", "true");

            // Hide the login form and display the welcome message and Logout button
            loginFormContainer.style.display = "none";
            welcomeMessage.style.display = "block";
            welcomeMessage.textContent = "Welcome, " + username;
            logoutButton.style.display = "block";
        } else {
            messageElement.textContent = "Invalid username or password. Please try again.";
            messageElement.style.color = "red"; // Change the message color to red for failure
        }
    });

    // Implement the logout functionality
    logoutButton.addEventListener("click", function (e) {
        e.preventDefault(); // Prevent the button from submitting the form

        // Clear the stored username and set "isLoggedIn" to "false" in local storage
        localStorage.removeItem("username");
        localStorage.setItem("isLoggedIn", "false"); // Set "isLoggedIn" to "false"
        localStorage.clear();

        // Show the login form and hide the welcome message and Logout button
        loginFormContainer.style.display = "block";
        welcomeMessage.style.display = "none";
        logoutButton.style.display = "none";

        // Clear the input fields
        usernameInput.value = "";
        passwordInput.value = "";

        // Clear any previous login message
        document.getElementById("loginMessage").textContent = "";
    });
});