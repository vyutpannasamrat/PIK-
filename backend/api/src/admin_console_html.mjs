export const ADMIN_CONSOLE_HTML = `<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Pik Internal Operations Console</title>
  <style>
    body { font-family: system-ui, sans-serif; margin: 24px; background: #0d0f14; color: #f6f7fb; }
    .card { background: #161922; border: 1px solid #2a2f3d; border-radius: 12px; padding: 16px; margin-bottom: 16px; }
    input, button { padding: 8px 12px; border-radius: 8px; border: 1px solid #3a4052; background: #0d0f14; color: #fff; }
    button { background: #ff4d6d; border: none; cursor: pointer; font-weight: 600; }
    .grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(220px, 1fr)); gap: 12px; }
  </style>
</head>
<body>
  <h1>Pik Internal Operations &amp; Trust/Safety Console</h1>
  <div class="card">
    <h3>Staff Sign In (Least-Privilege RBAC)</h3>
    <input id="email" placeholder="Staff email" />
    <input id="password" type="password" placeholder="Password" />
    <button onclick="login()">Sign In</button>
    <p id="status"></p>
  </div>
  <div class="grid" id="dashboard"></div>
  <div class="card">
    <h3>Moderation &amp; Support Queues</h3>
    <pre id="queues">Sign in to view authorized queues.</pre>
  </div>
  <script>
    let token = "";
    async function login() {
      const res = await fetch("/api/v1/admin/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email: document.getElementById("email").value, password: document.getElementById("password").value })
      });
      const json = await res.json();
      if (!res.ok) { document.getElementById("status").textContent = json.error?.message || "Login failed"; return; }
      token = json.data.accessToken;
      document.getElementById("status").textContent = "Signed in as " + json.data.displayName + " (" + json.data.role + ")";
      loadDashboard();
    }
    async function loadDashboard() {
      const d = await (await fetch("/api/v1/admin/dashboard", { headers: { Authorization: "Bearer " + token } })).json();
      document.getElementById("dashboard").innerHTML =
        "<div class='card'><b>Open Moderation Cases</b><br/>" + (d.data?.openModerationCases ?? 0) + "</div>" +
        "<div class='card'><b>Pending Support Tickets</b><br/>" + (d.data?.pendingSupportTickets ?? 0) + "</div>" +
        "<div class='card'><b>Escalated Incidents</b><br/>" + (d.data?.escalatedIncidents ?? 0) + "</div>";
    }
  </script>
</body>
</html>`;
