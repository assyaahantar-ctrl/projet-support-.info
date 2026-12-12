
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="model.Utilisateur" %>

<%
    // Vérifier la session
    Utilisateur utilisateur =
        (Utilisateur) session.getAttribute("utilisateur");

    if (utilisateur == null) {
        response.sendRedirect(
            request.getContextPath() + "/login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">

    <title>Accueil - Support Informatique</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f2f4f8;
            margin: 0;
            padding: 30px;
        }

        .container {
            width: 650px;
            margin: 30px auto;
            background-color: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        h1 {
            text-align: center;
            color: #2457a7;
        }

        h2 {
            color: #333;
        }

        .info {
            background-color: #eaf1fc;
            padding: 15px;
            border-radius: 5px;
        }

        .btn {
            display: inline-block;
            padding: 12px 20px;
            margin: 8px 0;
            background-color: #2457a7;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        .btn:hover {
            background-color: #163d78;
        }

        .logout {
            background-color: #dc3545;
        }

        .logout:hover {
            background-color: #a71d2a;
        }

        .success {
            color: green;
            background-color: #d4edda;
            padding: 12px;
            border-radius: 5px;
        }

        hr {
            margin: 25px 0;
        }
    </style>

</head>

<body>

<div class="container">

    <h1>Accueil - Support Informatique</h1>

    <hr>

    <h2>
        Bienvenue <%= utilisateur.getPrenom() %> !
    </h2>

    <p>Vous êtes connecté avec succès.</p>

    <div class="info">

        <p>
            <strong>Nom :</strong>
            <%= utilisateur.getNom() %>
        </p>

        <p>
            <strong>Prénom :</strong>
            <%= utilisateur.getPrenom() %>
        </p>

        <p>
            <strong>Votre rôle :</strong>
            <%= utilisateur.getRole() %>
        </p>

    </div>

    <hr>

    <h2>Gestion des tickets</h2>

    <%
        if ("ajout".equals(request.getParameter("success"))) {
    %>

        <p class="success">
            Ticket ajouté avec succès !
        </p>

    <%
        }
    %>

    <p>Créer un nouveau ticket :</p>

    <a class="btn"
       href="<%= request.getContextPath() %>/ajouterTicket">

        + Ajouter un nouveau ticket

    </a>

    <br><br>

    <p>Consulter la liste des tickets :</p>

    <a class="btn"
       href="<%= request.getContextPath() %>/tickets">

        Voir tous les tickets

    </a>

    <hr>

    <h2>Déconnexion</h2>

    <a class="btn logout"
       href="<%= request.getContextPath() %>/logout">

        Se déconnecter

    </a>

</div>

</body>
</html>
