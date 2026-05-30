<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/jsp/includes/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <%@ include file="/jsp/includes/head.jspf" %>
  <title>Consulter un compte</title>
</head>
<body>
<nav>
  <span class="nav-brand">Consulter un compte</span>
  <a class="nav-back" href="${pageContext.request.contextPath}/index.jsp">
    ← Accueil
  </a>
</nav>
<div class="page">
  <h1>Recherche compte</h1>
  <div class="card">
    <c:if test="${not empty error}">
      <div class="alert alert-error">⚠ ${error}</div>
    </c:if>

    <html:form action="/consultCompte" method="get">
      <div class="field" style="margin-bottom:16px">
        <label for="numCompte">Numéro de compte</label>
        <div class="row" style="gap:10px;align-items:center">
          <html:text property="numCompte" styleId="numCompte"/>
          <button type="submit" class="btn btn-outline" style="flex:0 0 auto">Rechercher</button>
        </div>
      </div>
    </html:form>

    <c:if test="${not empty compte}">
      <div style="border-top:1px solid var(--border);margin-top:20px;padding-top:20px">
        <table class="kv-table">
          <tr><td>Numéro</td>         <td><code style="font-size:13px">${compte[0]}</code></td></tr>
          <tr><td>Code client</td>    <td>${compte[1]}</td></tr>
          <tr><td>Date création</td>  <td>${compte[2]}</td></tr>
          <tr><td>Solde</td>
              <td><strong style="font-size:16px">${compte[3]}</strong> <span style="color:var(--muted);font-size:13px">MAD</span></td>
          </tr>
        </table>
      </div>
    </c:if>
  </div>
</div>
</body>
</html>
