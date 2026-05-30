<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/jsp/includes/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <%@ include file="/jsp/includes/head.jspf" %>
  <title>Opérations compte + période</title>
</head>
<body>
<nav>
  <span class="nav-brand">Compte + Période</span>
  <a class="nav-back" href="${pageContext.request.contextPath}/index.jsp">
    ← Accueil
  </a>
</nav>
<div class="page-wide">
  <h1>Opérations par compte et période</h1>

  <div class="card" style="margin-bottom:20px">
    <html:form action="/opsByCompteAndPeriod" method="post">
      <div class="row" style="align-items:flex-end;gap:12px">
        <div class="field" style="margin-bottom:0;width:140px;flex:0 0 auto">
          <label for="numCompte">N° compte</label>
          <html:text property="numCompte" styleId="numCompte"/>
        </div>
        <div class="field" style="margin-bottom:0;flex:1">
          <label for="dateDebut">Date début</label>
          <input type="date" name="dateDebut" id="dateDebut"/>
        </div>
        <div class="field" style="margin-bottom:0;flex:1">
          <label for="dateFin">Date fin</label>
          <input type="date" name="dateFin" id="dateFin"/>
        </div>
        <button type="submit" class="btn" style="flex:0 0 auto">Filtrer</button>
      </div>
    </html:form>
  </div>

  <c:if test="${not empty operations}">
    <p style="font-size:13px;color:var(--muted);margin-bottom:12px">
      Compte n° <strong style="color:var(--accent)">${numCompte}</strong>
      · Du <strong style="color:var(--accent)">${dateDebut}</strong>
      au <strong style="color:var(--accent)">${dateFin}</strong>
      — <strong>${operations.size()}</strong> opération(s)
    </p>
    <div class="card" style="padding:0;overflow:hidden">
      <table class="data-table">
        <thead>
          <tr><th>N° Op</th><th>Date</th><th>Type</th><th style="text-align:right">Montant (MAD)</th></tr>
        </thead>
        <tbody>
          <c:forEach var="op" items="${operations}">
            <tr>
              <td style="color:var(--muted);font-size:13px">${op[0]}</td>
              <td>${op[2]}</td>
              <td>
                <c:choose>
                  <c:when test="${op[4] eq 'D'}"><span class="badge badge-green">Dépôt</span></c:when>
                  <c:otherwise><span class="badge badge-red">Retrait</span></c:otherwise>
                </c:choose>
              </td>
              <td style="text-align:right;font-weight:500">${op[3]}</td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>
  </c:if>

  <c:if test="${not empty numCompte and empty operations}">
    <div class="card">
      <div class="empty">
        <span class="empty-icon">📭</span>
        Aucune opération trouvée.
      </div>
    </div>
  </c:if>
</div>
</body>
</html>
