package com.banque.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for the Client table.
 */
public class ClientDAO {

    // ----------------------------------------------------------------
    //  INSERT
    // ----------------------------------------------------------------
    public boolean addClient(String code, String nom, String adresse) throws SQLException {
        String sql = "INSERT INTO Client (CodeClient, NomClient, AdresseClient) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            ps.setString(2, nom);
            ps.setString(3, adresse);
            return ps.executeUpdate() > 0;
        }
    }

    // ----------------------------------------------------------------
    //  SELECT ALL
    // ----------------------------------------------------------------
    public List<String[]> getAllClients() throws SQLException {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT CodeClient, NomClient, AdresseClient FROM Client ORDER BY CodeClient";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new String[]{
                    rs.getString("CodeClient"),
                    rs.getString("NomClient"),
                    rs.getString("AdresseClient")
                });
            }
        }
        return list;
    }

    // ----------------------------------------------------------------
    //  SELECT BY CODE
    // ----------------------------------------------------------------
    public String[] getClientByCode(String code) throws SQLException {
        String sql = "SELECT CodeClient, NomClient, AdresseClient FROM Client WHERE CodeClient = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new String[]{
                        rs.getString("CodeClient"),
                        rs.getString("NomClient"),
                        rs.getString("AdresseClient")
                    };
                }
            }
        }
        return null;
    }

    // ----------------------------------------------------------------
    //  UPDATE
    // ----------------------------------------------------------------
    public boolean updateClient(String code, String nom, String adresse) throws SQLException {
        String sql = "UPDATE Client SET NomClient=?, AdresseClient=? WHERE CodeClient=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nom);
            ps.setString(2, adresse);
            ps.setString(3, code);
            return ps.executeUpdate() > 0;
        }
    }

    // ----------------------------------------------------------------
    //  DELETE
    // ----------------------------------------------------------------
    public boolean deleteClient(String code) throws SQLException {
        String sql = "DELETE FROM Client WHERE CodeClient=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            return ps.executeUpdate() > 0;
        }
    }

    // ----------------------------------------------------------------
    //  EXISTS check (used for validation)
    // ----------------------------------------------------------------
    public boolean clientExists(String code) throws SQLException {
        String sql = "SELECT 1 FROM Client WHERE CodeClient=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, code);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
