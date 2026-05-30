package com.banque.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for the Compte table.
 */
public class CompteDAO {

    // ----------------------------------------------------------------
    //  INSERT
    // ----------------------------------------------------------------
    public boolean addCompte(String codeClient, String dateCreation, double solde) throws SQLException {
        String sql = "INSERT INTO Compte (Code_Client, Date_Creation, Solde) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codeClient);
            ps.setDate(2, Date.valueOf(dateCreation));
            ps.setDouble(3, solde);
            return ps.executeUpdate() > 0;
        }
    }

    // ----------------------------------------------------------------
    //  SELECT BY NUM
    // ----------------------------------------------------------------
    public String[] getCompteByNum(int numCompte) throws SQLException {
        String sql = "SELECT Num_Compte, Code_Client, Date_Creation, Solde "
                   + "FROM Compte WHERE Num_Compte = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numCompte);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new String[]{
                        String.valueOf(rs.getInt("Num_Compte")),
                        rs.getString("Code_Client"),
                        rs.getString("Date_Creation"),
                        String.valueOf(rs.getDouble("Solde"))
                    };
                }
            }
        }
        return null;
    }

    // ----------------------------------------------------------------
    //  SELECT ALL COMPTES FOR A CLIENT
    // ----------------------------------------------------------------
    public List<String[]> getComptesByClient(String codeClient) throws SQLException {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT Num_Compte, Code_Client, Date_Creation, Solde "
                   + "FROM Compte WHERE Code_Client=? ORDER BY Num_Compte";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codeClient);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new String[]{
                        String.valueOf(rs.getInt("Num_Compte")),
                        rs.getString("Code_Client"),
                        rs.getString("Date_Creation"),
                        String.valueOf(rs.getDouble("Solde"))
                    });
                }
            }
        }
        return list;
    }

    // ----------------------------------------------------------------
    //  UPDATE SOLDE (after deposit or withdrawal)
    // ----------------------------------------------------------------
    public boolean updateSolde(int numCompte, double newSolde) throws SQLException {
        String sql = "UPDATE Compte SET Solde=? WHERE Num_Compte=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, newSolde);
            ps.setInt(2, numCompte);
            return ps.executeUpdate() > 0;
        }
    }

    // ----------------------------------------------------------------
    //  EXISTS check
    // ----------------------------------------------------------------
    public boolean compteExists(int numCompte) throws SQLException {
        String sql = "SELECT 1 FROM Compte WHERE Num_Compte=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numCompte);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    // ----------------------------------------------------------------
    //  GET CURRENT SOLDE
    // ----------------------------------------------------------------
    public double getSolde(int numCompte) throws SQLException {
        String sql = "SELECT Solde FROM Compte WHERE Num_Compte=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numCompte);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble("Solde");
            }
        }
        return 0.0;
    }
}
