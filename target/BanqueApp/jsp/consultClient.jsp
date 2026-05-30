<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/jsp/includes/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <%@ include file="/jsp/includes/head.jspf" %>
  <title>Consulter un client</title>
</head>
<body>
<nav>
  <span class="nav-brand">Consulter un client</span>
  <a class="nav-back" href="${pageContext.request.contextPath}/index.jsp">
    ← Accueil
  </a>
</nav>
<div class="page">
  <h1>Recherche client</h1>
  <div class="card">
    <c:if test="${not empty error}">
      <div class="alert alert-error">⚠ ${error}</div>
    </c:if>

    <html:form action="/consultClient" method="get">
      <div class="field" style="margin-bottom:16px">
        <label for="codeClient">Code client</label>
        <div class="row" style="gap:10px;align-items:center">
          <html:text property="codeClient" styleId="codeClient" maxlength="10"/>
          <button type="submit" class="btn btn-outline" style="flex:0 0 auto">Rechercher</button>
        </div>
      </div>
    </html:form>

    <c:if test="${not empty client}">
      <div style="border-top:1px solid var(--border);margin-top:20px;padding-top:20px">
        <table class="kv-table">
          <tr><td>Code client</td><td><code style="font-size:13px">${client[0]}</code></td></tr>
          <tr><td>Nom</td>        <td>${client[1]}</td></tr>
          <tr><td>Adresse</td>    <td>${client[2]}</td></tr>
        </table>
      </div>
    </c:if>
  </div>
</div>
</body>
</html>
