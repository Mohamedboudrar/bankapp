<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/jsp/includes/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <%@ include file="/jsp/includes/head.jspf" %>
  <title>Liste des clients</title>
</head>
<body>
<nav>
  <span class="nav-brand">Clients</span>
  <a class="nav-back" href="${pageContext.request.contextPath}/index.jsp">
    ← Accueil
  </a>
</nav>
<div class="page-wide">
  <h1>Tous les clients</h1>
  <div class="card" style="padding:0;overflow:hidden">
    <c:choose>
      <c:when test="${empty clients}">
        <div class="empty">
          <span class="empty-icon">👥</span>
          Aucun client enregistré.
        </div>
      </c:when>
      <c:otherwise>
        <table class="data-table">
          <thead>
            <tr>
              <th>Code</th>
              <th>Nom</th>
              <th>Adresse</th>
            </tr>
          </thead>
          <tbody>
            <c:forEach var="cl" items="${clients}">
              <tr>
                <td><code style="font-size:13px;color:var(--muted)">${cl[0]}</code></td>
                <td style="font-weight:500">${cl[1]}</td>
                <td style="color:var(--muted)">${cl[2]}</td>
              </tr>
            </c:forEach>
          </tbody>
        </table>
      </c:otherwise>
    </c:choose>
  </div>
</div>
</body>
</html>
