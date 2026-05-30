<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/jsp/includes/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <%@ include file="/jsp/includes/head.jspf" %>
  <title>Retrait</title>
</head>
<body>
<nav>
  <span class="nav-brand">Retrait</span>
  <a class="nav-back" href="${pageContext.request.contextPath}/index.jsp">
    ← Accueil
  </a>
</nav>
<div class="page">
  <h1>Retrait</h1>
  <div class="card">
    <div class="alert alert-error" style="margin-bottom:20px;background:#fffaf0;border-color:#f0d9a0;color:#7a5c10">
      ⚠ Le retrait sera refusé si le solde est insuffisant.
    </div>

    <c:if test="${not empty error}">
      <div class="alert alert-error">⚠ ${error}</div>
    </c:if>
    <logic:messagesPresent>
      <div class="errors-box">
        <html:errors/>
      </div>
    </logic:messagesPresent>

    <html:form action="/retrait" method="post">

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

      <html:hidden property="typeMouvement" value="R"/>
      <button type="submit" class="btn btn-red">Effectuer le retrait</button>

    </html:form>
  </div>
</div>
</body>
</html>
