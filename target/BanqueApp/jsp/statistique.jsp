<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/jsp/includes/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <%@ include file="/jsp/includes/head.jspf" %>
  <title>Statistiques</title>
  <style>
    .stat-cards { display: grid; grid-template-columns: 1fr 1fr; gap: 16px; margin-bottom: 28px; }
    .stat-card { background: var(--surface); border: 1px solid var(--border); border-radius: var(--radius); padding: 20px 24px; }
    .stat-label { font-size: 12px; font-weight: 600; text-transform: uppercase; letter-spacing: .5px; color: var(--muted); margin-bottom: 6px; }
    .stat-value { font-size: 28px; font-weight: 600; letter-spacing: -.5px; }
    .stat-sub   { font-size: 13px; color: var(--muted); margin-top: 4px; }
    .stat-bar   { height: 6px; border-radius: 3px; background: var(--border); margin-top: 14px; overflow: hidden; }
    .stat-fill  { height: 100%; border-radius: 3px; }
  </style>
</head>
<body>
<nav>
  <span class="nav-brand">Statistiques</span>
  <a class="nav-back" href="${pageContext.request.contextPath}/index.jsp">
    ← Accueil
  </a>
</nav>
<div class="page">
  <h1>Statistiques des opérations</h1>

  <div class="stat-cards">
    <div class="stat-card">
      <div class="stat-label" style="color:var(--green)">
        Entrées (Dépôts)
      </div>
      <div class="stat-value" style="color:var(--green)">${nbEntree}</div>
      <div class="stat-sub">opérations</div>
      <div class="stat-bar"><div class="stat-fill" style="background:var(--green);width:60%"></div></div>
    </div>
    <div class="stat-card">
      <div class="stat-label" style="color:var(--red)">
        Sorties (Retraits)
      </div>
      <div class="stat-value" style="color:var(--red)">${nbSortie}</div>
      <div class="stat-sub">opérations</div>
      <div class="stat-bar"><div class="stat-fill" style="background:var(--red);width:40%"></div></div>
    </div>
  </div>

  <div class="card" style="padding:0;overflow:hidden">
    <table class="data-table">
      <thead>
        <tr>
          <th>Catégorie</th>
          <th style="text-align:right">Nombre</th>
          <th style="text-align:right">Total (MAD)</th>
          <th style="text-align:right">Moyenne (MAD)</th>
        </tr>
      </thead>
      <tbody>
        <tr>
          <td><span class="badge badge-green">Entrée</span></td>
          <td style="text-align:right;font-weight:500">${nbEntree}</td>
          <td style="text-align:right;font-weight:500">${totalEntree}</td>
          <td style="text-align:right;color:var(--muted)">${moyEntree}</td>
        </tr>
        <tr>
          <td><span class="badge badge-red">Sortie</span></td>
          <td style="text-align:right;font-weight:500">${nbSortie}</td>
          <td style="text-align:right;font-weight:500">${totalSortie}</td>
          <td style="text-align:right;color:var(--muted)">${moySortie}</td>
        </tr>
      </tbody>
    </table>
  </div>
</div>
</body>
</html>
