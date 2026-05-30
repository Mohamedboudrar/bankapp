<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/jsp/includes/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <%@ include file="/jsp/includes/head.jspf" %>
  <title>Ajouter un client</title>
</head>
<body>
<nav>
  <span class="nav-brand">Ajouter un client</span>
  <a class="nav-back" href="${pageContext.request.contextPath}/index.jsp">
    ← Accueil
  </a>
</nav>
<div class="page">
  <h1>Nouveau client</h1>
  <div class="card">
    <c:if test="${not empty error}">
      <div class="alert alert-error">⚠ ${error}</div>
    </c:if>

    <logic:messagesPresent>
      <div class="errors-box">
        <html:errors/>
      </div>
    </logic:messagesPresent>

    <html:form action="/addClient" method="post">

      <div class="field">
        <label for="codeClient">Code client <span style="color:var(--red)">*</span></label>
        <html:text property="codeClient" styleId="codeClient" maxlength="10"/>
      </div>

      <div class="field">
        <label for="nomClient">Nom complet <span style="color:var(--red)">*</span></label>
        <html:text property="nomClient" styleId="nomClient" maxlength="50"/>
      </div>

      <div class="field" style="margin-bottom:24px">
        <label for="adresseClient">Adresse</label>
        <html:text property="adresseClient" styleId="adresseClient" maxlength="50"/>
      </div>

      <button type="submit" class="btn">Enregistrer</button>

    </html:form>
  </div>
</div>
</body>
</html>
