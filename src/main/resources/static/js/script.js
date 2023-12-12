document.addEventListener("DOMContentLoaded", function () {
    var usernameInput = document.getElementById("username");
    var passwordInput = document.getElementById("password");
    var signupUsernameInput = document.getElementById("signupUsername");
    var signupPasswordInput = document.getElementById("signupPassword");
    var loginFormContainer = document.getElementById("loginFormContainer");
    var welcomeMessage = document.getElementById("welcomeMessage");
    var logoutButton = document.getElementById("logoutButton");
    var signupForm = document.getElementById("signupForm");
    var loginForm = document.getElementById("loginForm");
    var toggleFormButton = document.getElementById("toggleFormButton");
    var loginTitle = document.getElementById("loginTitle");
    var signupTitle = document.getElementById("signupTitle");

    var searchForm = document.getElementById("searchForm");
    var dateInput = document.getElementById("date");


    // localStorage.setItem("isLoggedIn", "false");

    var storedUsername = localStorage.getItem("username");
    if (storedUsername) {
        loginFormContainer.style.display = "none";
        welcomeMessage.style.display = "block";
        welcomeMessage.textContent = "Welcome, " + storedUsername;
        logoutButton.style.display = "block";
    }

    signupForm.addEventListener("submit", function (e) {
        // Prevent the form from submitting immediately
        e.preventDefault();

        var username = signupUsernameInput.value;
        var password = signupPasswordInput.value;

        // Create a FormData object to serialize the form data
        var formData = new FormData(signupForm);

        // Use the Fetch API to submit the form data to the server
        fetch('/login/signup', {
            method: 'POST',
            body: formData,
        })
            .then(response => response.json())
            .then(data => {
                if (data.success) {
                    handleLogin(username);
                } else {
                    var messageElement = document.getElementById("loginMessage");
                    messageElement.textContent = data.message;
                    messageElement.style.color = "red";
                }
            })
            .catch(error => {
                console.error('Error:', error);
            });
    });

    loginForm.addEventListener("submit", function (e) {
        // Prevent the form from submitting immediately
        e.preventDefault();

        var username = usernameInput.value;
        var password = passwordInput.value;

        localStorage.setItem("loginUsername", username);

        var formData = new FormData();
        formData.append('username', username);
        formData.append('password', password);
        // var requestBody = 'username=' + encodeURIComponent(username) + '&password=' + encodeURIComponent(password);

        console.log("Login Form Data (FormData):" + formData);


        fetch('/login/loginUser', {
            method: 'POST',
            body: formData,
        })
            .then(response => response.json())
            .then(data => {
                if (data.success) {
                    handleLogin(username);
                } else {
                    var messageElement = document.getElementById("loginMessage");
                    messageElement.textContent = data.message;
                    messageElement.style.color = "red";
                }
            })
            .catch(error => {
                console.error('Error:', error);
            });
        localStorage.setItem("isLoggedIn", "true");
    });

    toggleFormButton.addEventListener("click", function () {
        // Toggle between login and signup forms
        if (loginForm.style.display === "block") {
            loginForm.style.display = "none";
            signupForm.style.display = "block";
            loginTitle.style.display = "none";
            signupTitle.style.display = "block";
            toggleFormButton.textContent = "Login";
        } else {
            loginForm.style.display = "block";
            signupForm.style.display = "none";
            loginTitle.style.display = "block";
            signupTitle.style.display = "none";
            toggleFormButton.textContent = "Sign Up";
        }
    });

    logoutButton.addEventListener("click", function (e) {
        handleLogout();
    });


    function handleLogin(username) {
        var messageElement = document.getElementById("loginMessage");
        messageElement.textContent = "Login successful!";
        messageElement.style.color = "green";

        localStorage.setItem("username", username);
        localStorage.setItem("isLoggedIn", "true");

        loginFormContainer.style.display = "none";
        welcomeMessage.style.display = "block";
        welcomeMessage.textContent = "Welcome, " + username;
        logoutButton.style.display = "block";
    }

    function handleLogout() {
        localStorage.removeItem("username");
        localStorage.setItem("isLoggedIn", "false");
        localStorage.clear();

        loginFormContainer.style.display = "block";
        welcomeMessage.style.display = "none";
        logoutButton.style.display = "none";

        usernameInput.value = "";
        passwordInput.value = "";
        signupUsernameInput.value = "";
        signupPasswordInput.value = "";

        document.getElementById("loginMessage").textContent = "";
    }

    // searchForm.addEventListener("submit", function (e) {
    //     e.preventDefault();
    //
    //     localStorage.setItem("isLoggedIn", "true");
    //
    //     var username = localStorage.getItem("loginUsername");
    //     var dateSearch = dateInput.value;
    //
    //     var formData = new FormData();
    //     formData.append('username', username);
    //     formData.append('date', dateSearch);
    //
    //     console.log("Login Form Data (FormData):" + formData);
    //     console.log(formData);
    //
    //     fetch('/usercenter/search', {
    //         method: 'POST',
    //         body: formData,
    //     })
    //         .then(response => response.json())
    //         .then(data => console.log(data))
    //         .catch(error => console.error('Error:', error));
    //
    // });

});