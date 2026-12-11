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
import models.SintaPoint;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SintaPointDAO {

    public int addSintaPoint(
            SintaPoint point) {

        String sql =
            "INSERT INTO sinta_points (" +
            "student_name," +
            "student_id," +
            "item_id," +
            "points_awarded," +
            "redemption_category," +
            "date_awarded" +
            ") VALUES (?,?,?,?,?,?)";

        try {

            Connection con =
                    DBConnection.connect();

            PreparedStatement pst =
                con.prepareStatement(
                        sql,
                        java.sql.Statement.RETURN_GENERATED_KEYS);

            pst.setString(
                    1,
                    point.getStudentName());

            pst.setString(
                    2,
                    point.getStudentId());

            pst.setInt(
                    3,
                    point.getItemId());

            pst.setInt(
                    4,
                    point.getPointsAwarded());

            pst.setString(
                    5,
                    point.getRedemptionCategory());

            pst.setString(
                    6,
                    point.getDateAwarded());

            int rowsAffected =
                pst.executeUpdate();

        if(rowsAffected > 0) {

            ResultSet rs =
                    pst.getGeneratedKeys();

            if(rs.next()) {

                return rs.getInt(1);
            }
        }

        return -1;

    } catch(Exception e) {

        e.printStackTrace();

        return -1;
    }
}
}
    
