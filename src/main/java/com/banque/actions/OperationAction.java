package com.banque.actions;

import com.banque.dao.CompteDAO;
import com.banque.dao.OperationDAO;
import com.banque.forms.OperationForm;
import org.apache.struts.action.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

public class OperationAction extends Action {

    private final OperationDAO operationDAO = new OperationDAO();
    private final CompteDAO    compteDAO    = new CompteDAO();

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
                                 HttpServletRequest request,
                                 HttpServletResponse response) throws Exception {

        String action = mapping.getParameter();

        switch (action != null ? action : "consultForm") {

            case "versement": {
                OperationForm of = (OperationForm) form;
                int numCompte = Integer.parseInt(of.getNumCompte().trim());
                double montant = Double.parseDouble(of.getMontant().trim());
                if (!compteDAO.compteExists(numCompte)) {
                    request.setAttribute("error", "Compte introuvable.");
                    return mapping.findForward("versementForm");
                }
                double ancienSolde = compteDAO.getSolde(numCompte);
                double nouveauSolde = ancienSolde + montant;
                operationDAO.addOperation(numCompte, of.getDateOperation().trim(), montant, "D");
                compteDAO.updateSolde(numCompte, nouveauSolde);
                request.setAttribute("message",
                    String.format("Versement de %.2f MAD effectué. Nouveau solde : %.2f MAD", montant, nouveauSolde));
                return mapping.findForward("success");
            }

            case "retrait": {
                OperationForm of = (OperationForm) form;
                int numCompte = Integer.parseInt(of.getNumCompte().trim());
                double montant = Double.parseDouble(of.getMontant().trim());
                if (!compteDAO.compteExists(numCompte)) {
                    request.setAttribute("error", "Compte introuvable.");
                    return mapping.findForward("retraitForm");
                }
                double ancienSolde = compteDAO.getSolde(numCompte);
                if (montant > ancienSolde) {
                    request.setAttribute("error",
                        String.format("Solde insuffisant (%.2f MAD disponible).", ancienSolde));
                    return mapping.findForward("retraitForm");
                }
                double nouveauSolde = ancienSolde - montant;
                operationDAO.addOperation(numCompte, of.getDateOperation().trim(), montant, "R");
                compteDAO.updateSolde(numCompte, nouveauSolde);
                request.setAttribute("message",
                    String.format("Retrait de %.2f MAD effectué. Nouveau solde : %.2f MAD", montant, nouveauSolde));
                return mapping.findForward("success");
            }

            case "consultOps": {
                String numStr = request.getParameter("numCompte");
                if (numStr != null && !numStr.trim().isEmpty()) {
                    int numCompte = Integer.parseInt(numStr.trim());
                    List<String[]> ops = operationDAO.getOperationsByCompte(numCompte);
                    request.setAttribute("operations", ops);
                    request.setAttribute("numCompte", numCompte);
                }
                return mapping.findForward("consultOps");
            }

            case "opsByPeriod": {
                OperationForm of = (OperationForm) form;
                String dateDebut = of.getDateDebut();
                String dateFin   = of.getDateFin();
                if (dateDebut != null && !dateDebut.isEmpty() &&
                    dateFin   != null && !dateFin.isEmpty()) {
                    List<String[]> ops = operationDAO.getOperationsByPeriod(dateDebut.trim(), dateFin.trim());
                    request.setAttribute("operations", ops);
                    request.setAttribute("dateDebut", dateDebut);
                    request.setAttribute("dateFin",   dateFin);
                }
                return mapping.findForward("opsByPeriod");
            }

            case "opsByCompteAndPeriod": {
                OperationForm of = (OperationForm) form;
                String numStr  = of.getNumCompte();
                String dateDebut = of.getDateDebut();
                String dateFin   = of.getDateFin();
                if (numStr != null && !numStr.trim().isEmpty() &&
                    dateDebut != null && !dateDebut.isEmpty() &&
                    dateFin   != null && !dateFin.isEmpty()) {
                    int numCompte = Integer.parseInt(numStr.trim());
                    List<String[]> ops = operationDAO.getOperationsByCompteAndPeriod(numCompte, dateDebut.trim(), dateFin.trim());
                    request.setAttribute("operations", ops);
                    request.setAttribute("numCompte", numCompte);
                    request.setAttribute("dateDebut", dateDebut);
                    request.setAttribute("dateFin",   dateFin);
                }
                return mapping.findForward("opsByCompteAndPeriod");
            }

            default:
                return mapping.findForward("consultForm");
        }
    }
}
