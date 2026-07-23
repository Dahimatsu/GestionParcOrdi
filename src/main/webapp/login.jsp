<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    boolean hasError = false;
    String error = "";

    if(request.getAttribute("error") != null) {
        hasError = true;
        error = request.getAttribute("error").toString();
    }
%>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login</title>

    <link href="<%= request.getContextPath() %>/assets/css/style.css" rel="stylesheet">
    <link href="<%= request.getContextPath() %>/assets/vendor/bootstrap/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= request.getContextPath() %>/assets/vendor/bootstrap/icons/bootstrap-icons.min.css" rel="stylesheet">

    <script src="<%= request.getContextPath() %>/assets/vendor/bootstrap/js/bootstrap.bundle.min.js" defer></script>
</head>
<body class="bg-light text-dark">
<main class="container mt-5">

    <div class="text-center mb-4">
        <h1 class="fw-bold">ETU4054</h1>
        <h2 class="text-secondary">
            Se Connecter
        </h2>
    </div>

    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow-sm border-0">
                <div class="card-body p-4">

                    <% if(hasError) { %>
                    <div class="alert alert-danger d-flex align-items-center" role="alert">
                        <i class="bi bi-exclamation-triangle-fill flex-shrink-0 me-2"></i>
                        <div>
                            <%= error %>
                        </div>
                    </div>
                    <% } %>

                    <form action="<%= request.getContextPath() %>/login" method="post">
                        <div class="mb-3">
                            <label for="username" class="form-label fw-bold">Username :</label>
                            <input type="text" name="username" id="username" class="form-control border-dark" required>
                        </div>

                        <div class="mb-3">
                            <label for="password" class="form-label fw-bold">Mot de passe:</label>
                            <input type="password" name="password" id="password" class="form-control border-dark" required/>
                        </div>

                        <div class="d-grid mt-4">
                            <button type="submit" class="btn btn-dark btn-lg">
                                Se Connecter
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</main>
</body>
</html>