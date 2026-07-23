<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Modele" %>
<%@ page import="model.Ordinateur" %>
<%
    boolean isModif = false;

    Ordinateur ordinateur = (Ordinateur) request.getAttribute("ordinateur");

    if(ordinateur != null) {
        isModif = true;
    }

    List<Modele> modeles = (List<Modele>) request.getAttribute("modeles");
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
            <% if(isModif) { %>
            Modifier l'ordinateur <%= ordinateur.getId() %>
            <% } else { %>
            Ajouter un ordinateur
            <% } %>
        </h2>
    </div>

    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow-sm border-0">
                <div class="card-body p-4">
                    <form action="<%= request.getContextPath() %>/ordi" method="post">
                        <% if(isModif) { %>
                        <input type="hidden" name="id" value="<%= ordinateur.getId() %>">
                        <% } %>

                        <div class="mb-3">
                            <label for="idModele" class="form-label fw-bold">Modèle :</label>
                            <select name="idModele" id="idModele" class="form-select border-dark" required>
                                <% if (modeles != null) {
                                    for (Modele modele : modeles) { %>
                                <option value="<%= modele.getId() %>" <% if(isModif && modele.getId() == ordinateur.getModele().getId()) { %> selected <% } %>>
                                    <%= modele.getMarque().getLibelle() %> <%= modele.getLibelle() %>
                                </option>
                                <%  }
                                } %>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label for="ram" class="form-label fw-bold">RAM (Go) :</label>
                            <input type="number" name="ram" id="ram" class="form-control border-dark" <% if(isModif) { %> value="<%= ordinateur.getRam() %>"<%}%> required/>
                        </div>

                        <div class="mb-3">
                            <label for="processeur" class="form-label fw-bold">Processeur :</label>
                            <input type="text" name="processeur" id="processeur" class="form-control border-dark" <% if(isModif) { %> value="<%= ordinateur.getProcesseur() %>"<%}%> required/>
                        </div>

                        <div class="mb-3">
                            <label for="stockage" class="form-label fw-bold">Stockage (Go) :</label>
                            <input type="number" name="stockage" id="stockage" class="form-control border-dark" <% if(isModif) { %> value="<%= ordinateur.getStockage() %>"<%}%> required/>
                        </div>

                        <div class="d-grid mt-4">
                            <button type="submit" class="btn btn-dark btn-lg">
                                <% if(isModif) { %>
                                Modifier
                                <% } else { %>
                                Enregistrer
                                <% } %>
                            </button>
                        </div>
                    </form>
                </div>
            </div>

            <div class="mt-4 text-center d-flex justify-content-center gap-3">
                <a href="<%= request.getContextPath() %>/ordi" class="btn btn-outline-dark">
                    <i class="bi bi-card-list"></i> Liste des ordinateurs
                </a>
                <% if(isModif) { %>
                <a href="<%= request.getContextPath() %>/form" class="btn btn-outline-dark">
                    <i class="bi bi-plus"></i> Ajouter un ordinateur
                </a>
                <% } %>
            </div>

        </div>
    </div>
</main>
</body>
</html>