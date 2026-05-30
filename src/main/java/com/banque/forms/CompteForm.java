package com.banque.forms;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;

import javax.servlet.http.HttpServletRequest;

/**
 * Struts ActionForm (Model) for Compte operations.
 * Bound to addCompte.jsp and consultCompte.jsp.
 */
public class CompteForm extends ActionForm {

    private static final long serialVersionUID = 1L;

    private String numCompte    = "";
    private String codeClient   = "";
    private String dateCreation = "";
    private String solde        = "";

    // ----------------------------------------------------------------
    //  Validation
    // ----------------------------------------------------------------
    @Override
    public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
        ActionErrors errors = new ActionErrors();

        if (codeClient == null || codeClient.trim().isEmpty()) {
            errors.add("codeClient", new ActionMessage("error.compte.client.required"));
        }

        if (dateCreation == null || dateCreation.trim().isEmpty()) {
            errors.add("dateCreation", new ActionMessage("error.compte.date.required"));
        } else if (!dateCreation.matches("\\d{4}-\\d{2}-\\d{2}")) {
            errors.add("dateCreation", new ActionMessage("error.compte.date.format"));
        }

        if (solde == null || solde.trim().isEmpty()) {
            errors.add("solde", new ActionMessage("error.compte.solde.required"));
        } else {
            try {
                double s = Double.parseDouble(solde.trim());
                if (s < 0) errors.add("solde", new ActionMessage("error.compte.solde.negative"));
            } catch (NumberFormatException e) {
                errors.add("solde", new ActionMessage("error.compte.solde.invalid"));
            }
        }

        return errors;
    }

    @Override
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        numCompte    = "";
        codeClient   = "";
        dateCreation = "";
        solde        = "";
    }

    // ----------------------------------------------------------------
    //  Getters & Setters
    // ----------------------------------------------------------------
    public String getNumCompte()    { return numCompte; }
    public void setNumCompte(String numCompte) { this.numCompte = numCompte; }

    public String getCodeClient()   { return codeClient; }
    public void setCodeClient(String codeClient) { this.codeClient = codeClient; }

    public String getDateCreation() { return dateCreation; }
    public void setDateCreation(String dateCreation) { this.dateCreation = dateCreation; }

    public String getSolde()        { return solde; }
    public void setSolde(String solde) { this.solde = solde; }
}
