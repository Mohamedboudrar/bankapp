package com.banque.forms;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;

import javax.servlet.http.HttpServletRequest;

/**
 * Struts ActionForm (Model) for Client operations.
 * Bound to addClient.jsp and consultClient.jsp.
 */
public class ClientForm extends ActionForm {

    private static final long serialVersionUID = 1L;

    private String codeClient    = "";
    private String nomClient     = "";
    private String adresseClient = "";

    // ----------------------------------------------------------------
    //  Validation
    // ----------------------------------------------------------------
    @Override
    public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
        ActionErrors errors = new ActionErrors();

        if (codeClient == null || codeClient.trim().isEmpty()) {
            errors.add("codeClient", new ActionMessage("error.client.code.required"));
        } else if (codeClient.trim().length() > 10) {
            errors.add("codeClient", new ActionMessage("error.client.code.length"));
        }

        if (nomClient == null || nomClient.trim().isEmpty()) {
            errors.add("nomClient", new ActionMessage("error.client.nom.required"));
        } else if (nomClient.trim().length() > 50) {
            errors.add("nomClient", new ActionMessage("error.client.nom.length"));
        }

        if (adresseClient != null && adresseClient.trim().length() > 50) {
            errors.add("adresseClient", new ActionMessage("error.client.adresse.length"));
        }

        return errors;
    }

    @Override
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        codeClient    = "";
        nomClient     = "";
        adresseClient = "";
    }

    // ----------------------------------------------------------------
    //  Getters & Setters
    // ----------------------------------------------------------------
    public String getCodeClient()    { return codeClient; }
    public void setCodeClient(String codeClient) { this.codeClient = codeClient; }

    public String getNomClient()     { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }

    public String getAdresseClient() { return adresseClient; }
    public void setAdresseClient(String adresseClient) { this.adresseClient = adresseClient; }
}
