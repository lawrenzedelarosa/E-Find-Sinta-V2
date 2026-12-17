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
import models.ActivityLog;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ActivityLogDAO {

    // Save a new activity log
    public boolean addActivityLog(ActivityLog log) {

        String sql
                = "INSERT INTO activity_logs ("
                + "user_id, "
                + "employee_name, "
                + "user_role, "
                + "action, "
                + "module, "
                + "record_id, "
                + "record_name, "
                + "old_values, "
                + "new_values, "
                + "description"
                + ") VALUES (?,?,?,?,?,?,?,?,?,?)";

        try (
                Connection con = DBConnection.connect(); PreparedStatement pst
                = con.prepareStatement(sql)) {

            pst.setInt(1, log.getUserId());
            pst.setString(2, log.getEmployeeName());
            pst.setString(3, log.getUserRole());
            pst.setString(4, log.getAction());
            pst.setString(5, log.getModule());
            pst.setInt(6, log.getRecordId());
            pst.setString(7, log.getRecordName());
            pst.setString(8, log.getOldValues());
            pst.setString(9, log.getNewValues());
            pst.setString(10, log.getDescription());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    // Retrieve activity history
    public ArrayList<ActivityLog> getAllActivityLogs() {

        ArrayList<ActivityLog> logs
                = new ArrayList<>();

        String sql
                = "SELECT * FROM activity_logs "
                + "ORDER BY created_at DESC, log_id DESC";

        try (
                Connection con = DBConnection.connect(); PreparedStatement pst
                = con.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                ActivityLog log
                        = new ActivityLog();

                log.setLogId(
                        rs.getInt("log_id"));

                log.setUserId(
                        rs.getInt("user_id"));

                log.setEmployeeName(
                        rs.getString("employee_name"));

                log.setUserRole(
                        rs.getString("user_role"));

                log.setAction(
                        rs.getString("action"));

                log.setModule(
                        rs.getString("module"));

                log.setRecordId(
                        rs.getInt("record_id"));

                log.setRecordName(
                        rs.getString("record_name"));

                log.setOldValues(
                        rs.getString("old_values"));

                log.setNewValues(
                        rs.getString("new_values"));

                log.setDescription(
                        rs.getString("description"));

                log.setCreatedAt(
                        rs.getTimestamp("created_at"));

                logs.add(log);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return logs;
    }
}
