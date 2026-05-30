<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/jsp/includes/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <%@ include file="/jsp/includes/head.jspf" %>
  <title>Banque — Accueil</title>
  <style>
    .hero { padding: 48px 0 32px; }
    .hero h1 { margin-bottom: 6px; }
    .hero p  { color: var(--muted); font-size: 14px; }
    .section-label {
      font-size: 11px; font-weight: 600; letter-spacing: .8px;
      text-transform: uppercase; color: var(--muted);
      margin: 32px 0 12px;
    }
    .menu-grid { display: grid; grid-template-columns: repeat(3,1fr); gap: 12px; }
    .menu-item {
      display: flex; align-items: center; gap: 14px;
      background: var(--surface); border: 1px solid var(--border);
      border-radius: var(--radius); padding: 16px 18px;
      text-decoration: none; color: var(--accent);
      transition: border-color .15s, box-shadow .15s;
    }
    .menu-item:hover { border-color: #bbb; box-shadow: 0 2px 8px rgba(0,0,0,.07); }
    .menu-icon {
      width: 36px; height: 36px; border-radius: 8px;
      background: var(--bg); display: flex; align-items: center;
      justify-content: center; flex-shrink: 0; font-size: 16px; color: var(--muted);
    }
    .menu-title { font-size: 14px; font-weight: 500; }
    .menu-sub   { font-size: 12px; color: var(--muted); margin-top: 2px; }
    @media (max-width: 860px) {
      .menu-grid { grid-template-columns: repeat(2,1fr); }
    }
    @media (max-width: 560px) {
      .menu-grid { grid-template-columns: 1fr; }
    }
  </style>
</head>
<body>
<nav>
  <span class="nav-brand">&#x1F3E6; Banque</span>
  
</nav>

<div class="page" style="max-width:760px">
  <div class="hero">
    <h1>Gestion des comptes bancaires</h1>
    <p>Système de gestion des clients, comptes et opérations</p>
  </div>

  <div class="section-label">Clients</div>
  <div class="menu-grid">
    <a class="menu-item" href="addClientForm.do">
      <div class="menu-icon">➕</div>
      <div><div class="menu-title">Ajouter</div><div class="menu-sub">Nouveau client</div></div>
    </a>
    <a class="menu-item" href="listClients.do">
      <div class="menu-icon">👥</div>
      <div><div class="menu-title">Liste</div><div class="menu-sub">Tous les clients</div></div>
    </a>
    <a class="menu-item" href="consultClient.do">
      <div class="menu-icon">🔎</div>
      <div><div class="menu-title">Consulter</div><div class="menu-sub">Recherche par code</div></div>
    </a>
  </div>

  <div class="section-label">Comptes</div>
  <div class="menu-grid" style="grid-template-columns:repeat(2,1fr)">
    <a class="menu-item" href="addCompteForm.do">
      <div class="menu-icon">💳</div>
      <div><div class="menu-title">Ouvrir un compte</div><div class="menu-sub">Nouveau compte</div></div>
    </a>
    <a class="menu-item" href="consultCompte.do">
      <div class="menu-icon">📄</div>
      <div><div class="menu-title">Consulter</div><div class="menu-sub">Recherche par numéro</div></div>
    </a>
  </div>

  <div class="section-label">Opérations</div>
  <div class="menu-grid">
    <a class="menu-item" href="versementForm.do">
      <div class="menu-icon" style="color:var(--green)">⬇</div>
      <div><div class="menu-title">Versement</div><div class="menu-sub">Dépôt sur un compte</div></div>
    </a>
    <a class="menu-item" href="retraitForm.do">
      <div class="menu-icon" style="color:var(--red)">⬆</div>
      <div><div class="menu-title">Retrait</div><div class="menu-sub">Retirer des fonds</div></div>
    </a>
    <a class="menu-item" href="consultOps.do">
      <div class="menu-icon">📋</div>
      <div><div class="menu-title">Historique</div><div class="menu-sub">Ops d'un compte</div></div>
    </a>
    <a class="menu-item" href="opsByPeriod.do">
      <div class="menu-icon">📅</div>
      <div><div class="menu-title">Par période</div><div class="menu-sub">Toutes les opérations</div></div>
    </a>
    <a class="menu-item" href="opsByCompteAndPeriod.do">
      <div class="menu-icon">⏳</div>
      <div><div class="menu-title">Compte + période</div><div class="menu-sub">Filtrer</div></div>
    </a>
    <a class="menu-item" href="statistiques.do">
      <div class="menu-icon">📈</div>
      <div><div class="menu-title">Statistiques</div><div class="menu-sub">Entrées / Sorties</div></div>
    </a>
  </div>
</div>
</body>
</html>
