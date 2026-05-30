<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/jsp/includes/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <%@ include file="/jsp/includes/head.jspf" %>
  <title>Historique des opérations</title>
</head>
<body>
<nav>
  <span class="nav-brand">Historique</span>
  <a class="nav-back" href="${pageContext.request.contextPath}/index.jsp">
    ← Accueil
  </a>
</nav>
<div class="page-wide">
  <h1>Opérations d'un compte</h1>

  <div class="card" style="margin-bottom:20px">
    <html:form action="/consultOps" method="get">
      <div class="row" style="align-items:flex-end;gap:12px">
        <div class="field" style="margin-bottom:0;flex:1">
          <label for="numCompte">Numéro de compte</label>
          <html:text property="numCompte" styleId="numCompte"/>
        </div>
        <button type="submit" class="btn" style="flex:0 0 auto">Afficher</button>
      </div>
    </html:form>
  </div>

  <c:if test="${not empty operations}">
    <p style="font-size:13px;color:var(--muted);margin-bottom:12px">
      Compte n° <strong style="color:var(--accent)">${numCompte}</strong>
      — <strong>${operations.size()}</strong> opération(s)
    </p>
    <div class="card" style="padding:0;overflow:hidden">
      <table class="data-table">
        <thead>
          <tr>
            <th>N° Op</th>
            <th>Date</th>
            <th>Type</th>
            <th style="text-align:right">Montant (MAD)</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="op" items="${operations}">
            <tr>
              <td style="color:var(--muted);font-size:13px">${op[0]}</td>
              <td>${op[2]}</td>
              <td>
                <c:choose>
                  <c:when test="${op[4] eq 'D'}">
                    <span class="badge badge-green">Dépôt</span>
                  </c:when>
                  <c:otherwise>
                    <span class="badge badge-red">Retrait</span>
                  </c:otherwise>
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
        Aucune opération trouvée pour ce compte.
      </div>
    </div>
  </c:if>
</div>
</body>
</html>
