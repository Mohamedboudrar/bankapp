package com.banque.forms;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;

import javax.servlet.http.HttpServletRequest;

/**
 * Struts ActionForm (Model) for Operation operations.
 * Bound to versement.jsp, retrait.jsp, consultOperations.jsp, opsByPeriod.jsp.
 */
public class OperationForm extends ActionForm {

    private static final long serialVersionUID = 1L;

    private String numCompte      = "";
    private String dateOperation  = "";
    private String montant        = "";
    private String typeMouvement  = "";   // D or R
    private String dateDebut      = "";
    private String dateFin        = "";

    // ----------------------------------------------------------------
    //  Validation
    // ----------------------------------------------------------------
    @Override
    public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
        ActionErrors errors = new ActionErrors();
        String action = mapping.getPath();

        // Num compte required for all operation actions
        if (numCompte == null || numCompte.trim().isEmpty()) {
            errors.add("numCompte", new ActionMessage("error.operation.compte.required"));
        } else {
            try { Integer.parseInt(numCompte.trim()); }
            catch (NumberFormatException e) {
                errors.add("numCompte", new ActionMessage("error.operation.compte.invalid"));
            }
        }

        // Deposit / Withdrawal specific validation
        if (action.contains("versement") || action.contains("retrait")) {
            if (dateOperation == null || dateOperation.trim().isEmpty()) {
                errors.add("dateOperation", new ActionMessage("error.operation.date.required"));
            } else if (!dateOperation.matches("\\d{4}-\\d{2}-\\d{2}")) {
                errors.add("dateOperation", new ActionMessage("error.operation.date.format"));
            }

            if (montant == null || montant.trim().isEmpty()) {
                errors.add("montant", new ActionMessage("error.operation.montant.required"));
            } else {
                try {
                    double m = Double.parseDouble(montant.trim());
                    if (m <= 0) errors.add("montant", new ActionMessage("error.operation.montant.positive"));
                } catch (NumberFormatException e) {
                    errors.add("montant", new ActionMessage("error.operation.montant.invalid"));
                }
            }
        }

        // Period search validation
        if (action.contains("period")) {
            if (dateDebut == null || dateDebut.trim().isEmpty()) {
                errors.add("dateDebut", new ActionMessage("error.operation.dateDebut.required"));
            }
            if (dateFin == null || dateFin.trim().isEmpty()) {
                errors.add("dateFin", new ActionMessage("error.operation.dateFin.required"));
            }
        }

        return errors;
    }

    @Override
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        numCompte     = "";
        dateOperation = "";
        montant       = "";
        typeMouvement = "";
        dateDebut     = "";
        dateFin       = "";
    }

    // ----------------------------------------------------------------
    //  Getters & Setters
    // ----------------------------------------------------------------
    public String getNumCompte()      { return numCompte; }
    public void setNumCompte(String numCompte) { this.numCompte = numCompte; }

    public String getDateOperation()  { return dateOperation; }
    public void setDateOperation(String dateOperation) { this.dateOperation = dateOperation; }

    public String getMontant()        { return montant; }
    public void setMontant(String montant) { this.montant = montant; }

    public String getTypeMouvement()  { return typeMouvement; }
    public void setTypeMouvement(String typeMouvement) { this.typeMouvement = typeMouvement; }

    public String getDateDebut()      { return dateDebut; }
    public void setDateDebut(String dateDebut) { this.dateDebut = dateDebut; }

    public String getDateFin()        { return dateFin; }
    public void setDateFin(String dateFin) { this.dateFin = dateFin; }
}
