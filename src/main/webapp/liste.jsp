<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Ordinateur" %>
<%
    List<Ordinateur> ordinateurs = (List<Ordinateur>) request.getAttribute("ordinateurs");
%>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des ordinateurs</title>

    <link href="<%= request.getContextPath() %>/assets/css/style.css" rel="stylesheet">
    <link href="<%= request.getContextPath() %>/assets/vendor/bootstrap/css/bootstrap.min.css" rel="stylesheet">
    <link href="<%= request.getContextPath() %>/assets/vendor/bootstrap/icons/bootstrap-icons.min.css" rel="stylesheet">

    <script src="<%= request.getContextPath() %>/assets/vendor/bootstrap/js/bootstrap.bundle.min.js" defer></script>
</head>
<body class="bg-light text-dark">

<main class="container mt-5">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <div>
            <h1 class="fw-bold mb-0">ETU4054</h1>
            <h2 class="text-secondary fs-4">Liste des ordinateurs</h2>
        </div>
        <div>
            <a href="<%= request.getContextPath() %>/form" class="btn btn-dark">
                <i class="bi bi-plus"></i> Ajouter un ordinateur
            </a>
            <a href="<%= request.getContextPath() %>/ordi/liste-etat" class="btn btn-dark">
                <i class="bi bi-plus"></i> Etat des ordinateurs
            </a>
        </div>
    </div>

    <div class="table-responsive bg-white rounded">
        <table class="table table-hover table-bordered mb-0 align-middle">
            <thead class="table-dark">
            <tr>
                <th class="text-center">Id</th>
                <th class="text-center">Marque</th>
                <th class="text-center">Modèle</th>
                <th class="text-center">RAM (Go)</th>
                <th class="text-center">Processeur</th>
                <th class="text-center">Stockage (Go)</th>
                <th class="text-center">Actions</th>
            </tr>
            </thead>
            <tbody>
            <% if (ordinateurs != null && !ordinateurs.isEmpty()) {
                for (Ordinateur ordinateur : ordinateurs) { %>
            <tr>
                <td class="fw-bold text-center"><%= ordinateur.getId() %></td>
                <td><%= ordinateur.getModele().getMarque().getLibelle() %></td>
                <td><%= ordinateur.getModele().getLibelle() %></td>
                <td class="text-center"><%= ordinateur.getRam() %></td>
                <td><%= ordinateur.getProcesseur() %></td>
                <td class="text-center"><%= ordinateur.getStockage() %></td>
                <td class="text-center">
                    <a href="<%= request.getContextPath() %>/form?idOrdi=<%= ordinateur.getId() %>" class="btn btn-sm btn-outline-dark me-2" title="Modifier">
                        <i class="bi bi-pencil-square"></i>
                    </a>
                    <a href="<%= request.getContextPath() %>/ordi?idOrdi=<%= ordinateur.getId() %>" class="btn btn-sm btn-outline-danger" title="Supprimer">
                        <i class="bi bi-trash"></i>
                    </a>
                </td>
            </tr>
            <%  }
            } else { %>
            <tr>
                <td colspan="7" class="text-center py-4 text-muted">Aucun ordinateur enregistré.</td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </div>

</main>

</body>
</html>