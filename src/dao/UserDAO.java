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
import models.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
    public User authenticateUser(
            String employeeId,
            String password) {

        User user = null;

        String sql =
                "SELECT * FROM users " +
                "WHERE employee_id = ? " +
                "AND password = ?";

        try {

            Connection con =
                    DBConnection.connect();

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setString(1, employeeId);
            pst.setString(2, password);

            ResultSet rs =
                    pst.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setUserId(
                        rs.getInt("user_id"));

                user.setEmployeeId(
                        rs.getString("employee_id"));

                user.setFullName(
                        rs.getString("full_name"));

                user.setPassword(
                        rs.getString("password"));

                user.setRole(
                        rs.getString("role"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return user;
    }
}
