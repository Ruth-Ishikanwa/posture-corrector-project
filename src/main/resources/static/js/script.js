function showAlert(message, duration) {
    const alertContainer = document.getElementById('alertContainer');
    alertContainer.textContent = message;

    // Add slideIn class to slide the alert in
    alertContainer.classList.add('slideIn');

    // Set up a timer to remove the slideIn class and add slideOut class after the specified duration
    setTimeout(() => {
        alertContainer.classList.remove('slideIn');
        alertContainer.classList.add('slideOut');

        // Set up a timer to reset the alert after the slide-out animation
        setTimeout(() => {
            alertContainer.textContent = '';
            alertContainer.classList.remove('slideOut');
        }, 1000); // Adjust the duration of the slide-out animation
    }, duration);
}

function checkValues() {
    var averageValue = document.getElementById("average").innerHTML;
    if (averageValue != null) {
        if (averageValue > 0 && averageValue < 200) {
            showAlert("You are in a suboptimal position!", 5000);
        } else if (averageValue > 0 && averageValue < 400) {
            showAlert("You are in a transitional posture!", 5000);
        } else if (averageValue > 0 && averageValue < 600) {
            showAlert("Your posture is good!", 5000);
        } else if (averageValue > 0 && averageValue < 800) {
            showAlert("You are in a extended alignment!", 5000);
        } else if (averageValue > 0 && averageValue < 1000) {
            showAlert("You are in a hyperextended alignment!", 5000);
        }
    }
}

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

});
function createPercentageChart(){
    fetch('/usercenter/posturePercentage')
        .then(response => response.json())
        .then(data => {
            console.log(data);
            // You can handle the response if needed

            var goodPosturePercentage = data.goodPosturePercentage;
            var badPosturePercentage = data.badPosturePercentage;

            // Create the donut chart
            var ctx = document.getElementById('postureChart').getContext('2d');
            var percentageChart = new Chart(ctx, {
                type: 'doughnut',
                data: {
                    labels: ['Good Posture', 'Bad Posture'],
                    datasets: [{
                        data: [goodPosturePercentage, badPosturePercentage],
                        backgroundColor: ['lightgreen', 'pink'],
                    }]
                },
                options: {
                    responsive: true,
                    maintainAspectRatio: false, // to custom width and height
                    width: 300,
                    height: 300,
                    plugins: {
                        legend: {
                            position: 'top',
                        },
                        title: {
                            display: true,
                            text: 'Posture Percentage'
                        }
                    }
                },
            });
        })
        .catch(error => {
            console.error('Error:', error);
        });
}
function submitForm (e){
    e.preventDefault();

    console.log("Form submitted");


    var username = localStorage.getItem("loginUsername");
    var date = document.getElementById("date").value;

    localStorage.setItem("searchDate", date);

    var formData = new FormData();
    formData.append("username", username);
    formData.append("date", date);

    console.log(formData); // Log for debugging
    console.log(formData.get("username")); // Log for debugging
    console.log(formData.get("date")); // Log for debugging

    fetch('/usercenter/search', {
        method: 'POST',
        body: formData,
    })
        .then(response => response.json()) // Extract JSON from the response
        .then(data => {
            // Handle the JSON data and update your Thymeleaf-based UI
            console.log(data);
        })
        .catch(error => {
            console.error('Error:', error);
            // Display an error message to the user or take appropriate actions
        });
    showAlert("Fetching data...", 5000);
    setTimeout(function () {
        location.reload();
    }, 2000);

}

function refreshPage(e) {
    e.preventDefault();
    location.reload();
    showAlert("Table updated!", 5000);
}

document.addEventListener("DOMContentLoaded", function () {
    function checkBoxVisibility() {
        console.log("Initial isLoggedIn value:", localStorage.getItem("isLoggedIn"));
        var isLoggedIn = localStorage.getItem("isLoggedIn");
        console.log("isLoggedIn:", isLoggedIn); // Log for debugging

        var boxWithText = document.getElementById("boxWithText");
        var table = document.getElementById("table");
        var information = document.getElementById("information");
        var extra = document.getElementById("extras");
        var searchForm = document.getElementById("searchForm");
        var chart = document.getElementById("myChart");
        var chartButton = document.getElementById("generateChartButton");

        if (isLoggedIn === "true") {
            console.log("User is logged in."); // Log for debugging
            boxWithText.style.display = "none";
            table.style.display = "block";
            extra.style.display = "block";
            information.style.display = "block";
            searchForm.style.display = "block";
            chart.style.display = "block";
            chartButton.style.display = "block";
        } else {
            console.log("User is not logged in."); // Log for debugging
            boxWithText.style.display = "block";
            table.style.display = "none";
            extra.style.display = "none";
            information.style.display = "none";
            searchForm.style.display = "none";
            chart.style.display = "none";
            chartButton.style.display = "none";
        }
    }

    checkBoxVisibility();
    setInterval(checkValues, 60 * 1000);

    window.addEventListener("storage", function (e) {
        console.log("Storage event triggered"); // Log for debugging

        if (e.key === "isLoggedIn" && e.newValue === "false") {
            checkBoxVisibility();
        }
    });
});

function createChart(values, timestamps, e) {
    e.preventDefault();

    var username = localStorage.getItem("loginUsername");

    const data = {
        labels: timestamps,
        datasets: [{
            label: username,
            data: values.map(mapToCategory),
            fill: false,
            borderColor: 'rgb(75, 192, 192)',
            tension: 0.1
        }]
    };

    var ctx = document.getElementById('myChart').getContext('2d');
    var myChart = new Chart(ctx, {
        type: 'line',
        data: data,
        options: {
            scales: {
                y: {
                    type: 'category',
                    labels: ['Hyperextended Alignment', 'Extended Alignment', 'Neutral Alignment', 'Transitional Posture', 'Suboptimal Alignment'],
                }
            },
            responsive: true,
            plugins: {
                legend: {
                    position: 'top',
                },
                title: {
                    display: true,
                    text: 'Posture data for the day'
                }
            }
        },
    });
}

// Function to map values to category indices
function mapToCategory(value) {
    if (value < 200) {
        return "Suboptimal Alignment";
    } else if (value < 400) {
        return "Transitional Posture";
    } else if (value < 600) {
        return "Neutral Alignment";
    } else if (value < 800) {
        return "Extended Alignment";
    } else {
        return "Hyperextended Alignment";
    }
}