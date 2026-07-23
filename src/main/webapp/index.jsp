<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestion parc ordinateur</title>

    <link href="<%= request.getContextPath() %>/assets/css/style.css" rel="stylesheet">
    <link href="<%= request.getContextPath() %>/assets/vendor/bootstrap/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= request.getContextPath() %>/assets/vendor/bootstrap/icons/bootstrap-icons.min.css" rel="stylesheet">

    <script src="<%= request.getContextPath() %>/assets/vendor/bootstrap/js/bootstrap.bundle.min.js" defer></script>
</head>
<body class="bg-light text-dark d-flex align-items-center vh-100">
<main class="container text-center">

    <h1 class="display-4 fw-bold mb-3">ETU4054</h1>
    <h2 class="text-secondary mb-5">Gestion de parc d'ordinateur</h2>

    <div class="d-flex justify-content-center gap-4">
        <a href="form" class="btn btn-dark btn-lg px-4 py-3 shadow-sm">
            <i class="bi bi-plus fs-4 d-block mb-2"></i> Ajouter un ordinateur
        </a>
        <a href="ordi" class="btn btn-outline-dark btn-lg px-4 py-3 shadow-sm bg-white">
            <i class="bi bi-card-list fs-4 d-block mb-2"></i> Liste Ordinateur
        </a>
    </div>

</main>
</body>
</html>