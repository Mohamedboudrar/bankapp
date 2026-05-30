<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/jsp/includes/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <%@ include file="/jsp/includes/head.jspf" %>
  <title>Ouvrir un compte</title>
</head>
<body>
<nav>
  <span class="nav-brand">Ouvrir un compte</span>
  <a class="nav-back" href="${pageContext.request.contextPath}/index.jsp">
    ← Accueil
  </a>
</nav>
<div class="page">
  <h1>Nouveau compte</h1>
  <div class="card">
    <c:if test="${not empty error}">
      <div class="alert alert-error">⚠ ${error}</div>
    </c:if>
    <logic:messagesPresent>
      <div class="errors-box">
        <html:errors/>
      </div>
    </logic:messagesPresent>

    <html:form action="/addCompte" method="post">

      <div class="field">
        <label for="codeClient">Code client <span style="color:var(--red)">*</span></label>
        <html:text property="codeClient" styleId="codeClient" maxlength="10"/>
      </div>

      <div class="field">
        <label for="dateCreation">Date de création <span style="color:var(--red)">*</span></label>
        <input type="date" name="dateCreation" id="dateCreation"/>
      </div>

      <div class="field" style="margin-bottom:24px">
        <label for="solde">Solde initial (MAD) <span style="color:var(--red)">*</span></label>
        <html:text property="solde" styleId="solde"/>
      </div>

      <button type="submit" class="btn">Créer le compte</button>

    </html:form>
  </div>
</div>
</body>
</html>
