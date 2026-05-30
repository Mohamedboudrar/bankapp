package com.banque.actions;

import com.banque.dao.ClientDAO;
import com.banque.dao.CompteDAO;
import com.banque.forms.CompteForm;
import org.apache.struts.action.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class CompteAction extends Action {

    private final CompteDAO compteDAO = new CompteDAO();
    private final ClientDAO clientDAO = new ClientDAO();

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
                                 HttpServletRequest request,
                                 HttpServletResponse response) throws Exception {

        String action = mapping.getParameter();

        switch (action != null ? action : "consultForm") {

            case "add": {
                CompteForm cf = (CompteForm) form;
                if (!clientDAO.clientExists(cf.getCodeClient().trim())) {
                    request.setAttribute("error", "Code client introuvable : " + cf.getCodeClient());
                    return mapping.findForward("addForm");
                }
                boolean ok = compteDAO.addCompte(
                    cf.getCodeClient().trim(),
                    cf.getDateCreation().trim(),
                    Double.parseDouble(cf.getSolde().trim())
                );
                if (ok) {
                    request.setAttribute("message", "Compte créé avec succès.");
                    return mapping.findForward("success");
                } else {
                    request.setAttribute("error", "Erreur lors de la création du compte.");
                    return mapping.findForward("addForm");
                }
            }

            case "addForm":
                return mapping.findForward("addForm");

            case "consult": {
                String numStr = request.getParameter("numCompte");
                if (numStr == null || numStr.trim().isEmpty()) {
                    return mapping.findForward("consultForm");
                }
                try {
                    int num = Integer.parseInt(numStr.trim());
                    String[] compte = compteDAO.getCompteByNum(num);
                    if (compte != null) {
                        request.setAttribute("compte", compte);
                        return mapping.findForward("consultResult");
                    } else {
                        request.setAttribute("error", "Aucun compte trouvé avec le numéro : " + num);
                        return mapping.findForward("consultForm");
                    }
                } catch (NumberFormatException e) {
                    request.setAttribute("error", "Numéro de compte invalide.");
                    return mapping.findForward("consultForm");
                }
            }

            default:
                return mapping.findForward("consultForm");
        }
    }
}
