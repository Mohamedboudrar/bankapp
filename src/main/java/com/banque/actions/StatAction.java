package com.banque.actions;

import com.banque.dao.OperationDAO;
import org.apache.struts.action.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Struts Action (Controller) for statistique.jsp.
 * Computes total and average amounts per operation type.
 */
public class StatAction extends Action {

    private final OperationDAO operationDAO = new OperationDAO();

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
                                 HttpServletRequest request,
                                 HttpServletResponse response) throws Exception {

        // double[]{nbEntree, totalEntree, nbSortie, totalSortie}
        double[] stats = operationDAO.getStatistiques();

        double nbEntree    = stats[0];
        double totalEntree = stats[1];
        double nbSortie    = stats[2];
        double totalSortie = stats[3];

        double moyEntree = (nbEntree > 0) ? totalEntree / nbEntree : 0;
        double moySortie = (nbSortie > 0) ? totalSortie / nbSortie : 0;

        request.setAttribute("nbEntree",    (long) nbEntree);
        request.setAttribute("totalEntree", String.format("%.2f", totalEntree));
        request.setAttribute("moyEntree",   String.format("%.2f", moyEntree));
        request.setAttribute("nbSortie",    (long) nbSortie);
        request.setAttribute("totalSortie", String.format("%.2f", totalSortie));
        request.setAttribute("moySortie",   String.format("%.2f", moySortie));

        return mapping.findForward("stats");
    }
}
