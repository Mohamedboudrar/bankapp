package com.banque.actions;

import com.banque.dao.ClientDAO;
import com.banque.forms.ClientForm;
import org.apache.struts.action.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

public class ClientAction extends Action {

    private final ClientDAO clientDAO = new ClientDAO();

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
                                 HttpServletRequest request,
                                 HttpServletResponse response) throws Exception {

        String action = mapping.getParameter();

        switch (action != null ? action : "list") {

            case "add": {
                ClientForm cf = (ClientForm) form;
                boolean ok = clientDAO.addClient(
                    cf.getCodeClient().trim(),
                    cf.getNomClient().trim(),
                    cf.getAdresseClient().trim()
                );
                if (ok) {
                    request.setAttribute("message", "Client ajouté avec succès.");
                    return mapping.findForward("success");
                } else {
                    request.setAttribute("error", "Erreur lors de l'ajout du client.");
                    return mapping.findForward("failure");
                }
            }

            case "list": {
                List<String[]> clients = clientDAO.getAllClients();
                request.setAttribute("clients", clients);
                return mapping.findForward("list");
            }

            case "consult": {
                String code = request.getParameter("codeClient");
                if (code == null || code.trim().isEmpty()) {
                    return mapping.findForward("consultForm");
                }
                String[] client = clientDAO.getClientByCode(code.trim());
                if (client != null) {
                    request.setAttribute("client", client);
                    return mapping.findForward("consultResult");
                } else {
                    request.setAttribute("error", "Aucun client trouvé avec le code : " + code);
                    return mapping.findForward("consultForm");
                }
            }

            default:
                return mapping.findForward("list");
        }
    }
}
