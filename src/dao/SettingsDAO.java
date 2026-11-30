/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author Lawrenze
 */

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SettingsDAO {

    public String getUnclaimedPin() {
        String pin = "";

        String sql = "SELECT setting_value FROM system_settings WHERE setting_key = ?";

        try (Connection conn = DBConnection.connect();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, "unclaimed_pin");

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                pin = rs.getString("setting_value");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return pin;
    }
}
