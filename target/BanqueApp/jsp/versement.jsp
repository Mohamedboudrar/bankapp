<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/jsp/includes/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <%@ include file="/jsp/includes/head.jspf" %>
  <title>Versement</title>
</head>
<body>
<nav>
  <span class="nav-brand">Versement</span>
  <a class="nav-back" href="${pageContext.request.contextPath}/index.jsp">
    ← Accueil
  </a>
</nav>
<div class="page">
  <h1>Dépôt</h1>
  <div class="card">
    <div class="alert alert-info" style="margin-bottom:20px">
      ℹ Le solde du compte sera crédité du montant saisi.
    </div>

    <c:if test="${not empty error}">
      <div class="alert alert-error">⚠ ${error}</div>
    </c:if>
    <logic:messagesPresent>
      <div class="errors-box">
        <html:errors/>
      </div>
    </logic:messagesPresent>

    <html:form action="/versement" method="post">

      <div class="field">
        <label for="numCompte">Numéro de compte <span style="color:var(--red)">*</span></label>
        <html:text property="numCompte" styleId="numCompte"/>
      </div>

      <div class="field">
        <label for="dateOperation">Date de l'opération <span style="color:var(--red)">*</span></label>
        <input type="date" name="dateOperation" id="dateOperation"/>
      </div>

      <div class="field" style="margin-bottom:24px">
        <label for="montant">Montant (MAD) <span style="color:var(--red)">*</span></label>
        <html:text property="montant" styleId="montant"/>
      </div>

      <html:hidden property="typeMouvement" value="D"/>
      <button type="submit" class="btn btn-green">Effectuer le versement</button>

    </html:form>
  </div>
</div>
</body>
</html>
