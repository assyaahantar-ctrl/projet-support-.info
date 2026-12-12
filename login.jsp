
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Connexion</title>
</head>
<body>

    <h1>Connexion</h1>

    <%
        String erreur = (String) request.getAttribute("erreur");
        if (erreur != null) {
    %>
        <p style="color:red;"><%= erreur %></p>
    <%
        }
    %>

    <form action="${pageContext.request.contextPath}/login"
          method="post">

        <label>Email :</label>
        <input type="email" name="email" required>

        <br><br>

        <label>Mot de passe :</label>
        <input type="password" name="motDePasse" required>

        <br><br>

        <button type="submit">Se connecter</button>

    </form>

</body>
</html>
