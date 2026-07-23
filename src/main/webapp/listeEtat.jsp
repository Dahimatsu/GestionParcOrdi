<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    int nbOrdiFonctionnel = (int)request.getAttribute("ordiFonctionnel");
    int nbOrdiNonFonctionnel = (int)request.getAttribute("ordiNonFonctionnel");

    int nbOrdiMatyAlim = (int)request.getAttribute("ordiMatyAlim");
    int nbOrdiMatyDur = (int)request.getAttribute("ordiMatyDur");
    int nbOrdiMatyMere = (int)request.getAttribute("ordiMatyMere");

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
            <h2 class="text-secondary fs-4">Etat des ordinateurs</h2>
        </div>
        <a href="<%= request.getContextPath() %>/form" class="btn btn-dark">
            <i class="bi bi-plus"></i> Ajouter un ordinateur
        </a>
    </div>

    <div>
        <p>Nombre Ordi fonctionnel : <%= nbOrdiFonctionnel %></p>
        <p>Nombre Ordi Non fonctionnel : <%= nbOrdiNonFonctionnel %></p>
    </div>

    <form method="get" action="<%= request.getContextPath() %>/ordi/liste-etat" class="d-inline">
        <div>
            <label for="date_etat" class="form-label fw-bold">Date :</label>
            <input type="date" name="date_etat" id="date_etat" class="form-control border-dark">
        </div>
        <button type="submit" class="btn btn-dark btn-lg">
            Valider
        </button>
    </form>

    <div class="table-responsive bg-white rounded mt-4">
        <table class="table table-hover table-bordered mb-0 align-middle">
            <thead class="table-dark">
            <tr>
                <th class="text-center">Alimentation</th>
                <th class="text-center">Disque Dûr</th>
                <th class="text-center">Carte Mère</th>
            </tr>
            </thead>
            <tbody>
            <tr>
                <td class="fw-bold text-center"><%= nbOrdiMatyAlim %></td>
                <td class="fw-bold text-center"><%= nbOrdiMatyDur %></td>
                <td class="fw-bold text-center"><%= nbOrdiMatyMere %></td>
            </tr>
            </tbody>
        </table>
    </div>

</main>

</body>
</html>