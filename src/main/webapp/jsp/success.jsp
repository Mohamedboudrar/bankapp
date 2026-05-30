<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/jsp/includes/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <%@ include file="/jsp/includes/head.jspf" %>
  <title>Succès</title>
</head>
<body>
<nav>
  <span class="nav-brand">Opération réussie</span>
  <a class="nav-back" href="${pageContext.request.contextPath}/index.jsp">
    ← Accueil
  </a>
</nav>
<div class="page">
  <div class="card" style="text-align:center;padding:56px 32px">
    <div style="width:52px;height:52px;border-radius:50%;background:var(--green-bg);
                display:flex;align-items:center;justify-content:center;
                margin:0 auto 20px;font-size:20px;color:var(--green)">
      ✓
    </div>
    <p style="font-size:16px;font-weight:500;margin-bottom:8px">${message}</p>
    <p style="font-size:13px;color:var(--muted);margin-bottom:28px">Opération enregistrée avec succès.</p>
    <a href="${pageContext.request.contextPath}/index.jsp" class="btn btn-outline">
      Retour à l'accueil
    </a>
  </div>
</div>
</body>
</html>
