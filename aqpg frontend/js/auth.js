const backendUrl = "http://localhost:2525/api/auth";

// ------------------- LOGIN -------------------
const loginForm = document.getElementById("loginForm");
if (loginForm) {
  loginForm.addEventListener("submit", async (e) => {
    e.preventDefault();
    const email = document.getElementById("loginEmail").value;
    const password = document.getElementById("loginPassword").value;

    try {
      const response = await fetch(`${backendUrl}/login?email=${email}&password=${password}`, {
        method: "POST"
      });
      if (!response.ok) throw new Error("Invalid credentials");
      const user = await response.json();

      // store in localStorage
      localStorage.setItem("user", JSON.stringify(user));

      if (user.role === "ADMIN") {
        window.location.href = "admin-dashboard.html";
      } else if (user.role === "FACULTY") {
        window.location.href = "faculty-dashboard.html";
      }
    } catch (error) {
      alert("Login failed: " + error.message);
    }
  });
}

// ------------------- REGISTER -------------------
const registerForm = document.getElementById("registerForm");
if (registerForm) {
  registerForm.addEventListener("submit", async (e) => {
    e.preventDefault();
    const name = document.getElementById("name").value;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const role = document.getElementById("role").value;

    try {
      const response = await fetch(
        `${backendUrl}/register?name=${name}&email=${email}&password=${password}&role=${role}`,
        { method: "POST" }
      );
      if (!response.ok) throw new Error("Registration failed");
      alert("Registration successful! Please log in.");
      window.location.href = "index.html";
    } catch (error) {
      alert("Error: " + error.message);
    }
  });
}
