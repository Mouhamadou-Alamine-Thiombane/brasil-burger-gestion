package com.brasilburger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BurgerDAO {

    // Ajouter un burger
    public static void ajouterBurger(Burger burger) {
        String sql = "INSERT INTO burgers (nom, prix, image_url, description) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, burger.getNom());
            pstmt.setDouble(2, burger.getPrix());
            pstmt.setString(3, burger.getImageUrl());
            pstmt.setString(4, burger.getDescription());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        burger.setId(rs.getInt(1));
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Erreur lors de l'ajout du burger: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Recuperer tous les burgers
    public static List<Burger> getAllBurgers() {
        List<Burger> burgers = new ArrayList<>();
        String sql = "SELECT * FROM burgers WHERE est_archive = false ORDER BY nom";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Burger burger = new Burger(
                        rs.getString("nom"),
                        rs.getDouble("prix"),
                        rs.getString("image_url"),
                        rs.getString("description")
                );
                burger.setId(rs.getInt("id"));
                burger.setArchive(rs.getBoolean("est_archive"));
                burgers.add(burger);
            }

        } catch (SQLException e) {
            System.err.println("Erreur lors de la recuperation des burgers: " + e.getMessage());
            e.printStackTrace();
        }

        return burgers;
    }

    // Archiver un burger
    public static void archiverBurger(int id) {
        String sql = "UPDATE burgers SET est_archive = true WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erreur lors de l'archivage du burger: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Compter les burgers
    public static int countBurgers() {
        String sql = "SELECT COUNT(*) FROM burgers WHERE est_archive = false";
        int count = 0;

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (SQLException e) {
            System.err.println("Erreur lors du comptage des burgers: " + e.getMessage());
            e.printStackTrace();
        }

        return count;
    }
}

