package com.banque.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for the Operation table.
 */
public class OperationDAO {

    // ----------------------------------------------------------------
    //  INSERT OPERATION  (D = Depot, R = Retrait)
    // ----------------------------------------------------------------
    public boolean addOperation(int numCompte, String dateOp,
                                double montant, String type) throws SQLException {
        String sql = "INSERT INTO Operation "
                   + "(Num_Compte, Date_Operation, Montant_mouvement, Type_mouvement) "
                   + "VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numCompte);
            ps.setDate(2, Date.valueOf(dateOp));
            ps.setDouble(3, montant);
            ps.setString(4, type);
            return ps.executeUpdate() > 0;
        }
    }

    // ----------------------------------------------------------------
    //  ALL OPERATIONS FOR A COMPTE
    // ----------------------------------------------------------------
    public List<String[]> getOperationsByCompte(int numCompte) throws SQLException {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT Num_operation, Num_Compte, Date_Operation, "
                   + "Montant_mouvement, Type_mouvement "
                   + "FROM Operation WHERE Num_Compte=? ORDER BY Date_Operation DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numCompte);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(rowToArray(rs));
            }
        }
        return list;
    }

    // ----------------------------------------------------------------
    //  OPERATIONS BETWEEN TWO DATES  (all comptes)
    // ----------------------------------------------------------------
    public List<String[]> getOperationsByPeriod(String dateDebut,
                                                 String dateFin) throws SQLException {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT Num_operation, Num_Compte, Date_Operation, "
                   + "Montant_mouvement, Type_mouvement "
                   + "FROM Operation "
                   + "WHERE Date_Operation BETWEEN ? AND ? "
                   + "ORDER BY Date_Operation DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(dateDebut));
            ps.setDate(2, Date.valueOf(dateFin));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(rowToArray(rs));
            }
        }
        return list;
    }

    // ----------------------------------------------------------------
    //  OPERATIONS BETWEEN TWO DATES FOR A GIVEN COMPTE
    // ----------------------------------------------------------------
    public List<String[]> getOperationsByCompteAndPeriod(int numCompte,
                                                          String dateDebut,
                                                          String dateFin) throws SQLException {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT Num_operation, Num_Compte, Date_Operation, "
                   + "Montant_mouvement, Type_mouvement "
                   + "FROM Operation "
                   + "WHERE Num_Compte=? AND Date_Operation BETWEEN ? AND ? "
                   + "ORDER BY Date_Operation DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numCompte);
            ps.setDate(2, Date.valueOf(dateDebut));
            ps.setDate(3, Date.valueOf(dateFin));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(rowToArray(rs));
            }
        }
        return list;
    }

    // ----------------------------------------------------------------
    //  STATISTICS  — returns double[]{nbEntree, totalEntree, nbSortie, totalSortie}
    // ----------------------------------------------------------------
    public double[] getStatistiques() throws SQLException {
        String sql = "SELECT Type_mouvement, "
                   + "COUNT(*) AS nb, SUM(Montant_mouvement) AS total "
                   + "FROM Operation GROUP BY Type_mouvement";
        double nbEntree = 0, totalEntree = 0, nbSortie = 0, totalSortie = 0;
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                String type = rs.getString("Type_mouvement");
                if ("D".equals(type)) {
                    nbEntree    = rs.getDouble("nb");
                    totalEntree = rs.getDouble("total");
                } else if ("R".equals(type)) {
                    nbSortie    = rs.getDouble("nb");
                    totalSortie = rs.getDouble("total");
                }
            }
        }
        return new double[]{nbEntree, totalEntree, nbSortie, totalSortie};
    }

    // ----------------------------------------------------------------
    //  Helper
    // ----------------------------------------------------------------
    private String[] rowToArray(ResultSet rs) throws SQLException {
        return new String[]{
            String.valueOf(rs.getInt("Num_operation")),
            String.valueOf(rs.getInt("Num_Compte")),
            rs.getString("Date_Operation"),
            String.valueOf(rs.getDouble("Montant_mouvement")),
            rs.getString("Type_mouvement")
        };
    }
}
