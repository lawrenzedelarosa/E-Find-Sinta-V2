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
import models.Item;

import java.sql.Connection;
import java.sql.PreparedStatement;

import java.sql.ResultSet;
import java.sql.Statement;
public class ItemDAO {
    public int addItem(Item item) {

    String sql =
    "INSERT INTO items (" +
    "category," +
    "item_name," +
    "description," +
    "color," +
    "brand_model," +
    "amount," +
    "unique_identifier," +
    "surrendered_by," +
    "surrendered_student_id," +
    "storage_location," +
    "receiver," +
    "image_path," +
    "date_found," +
    "time_found," +
    "location_found," +
    "status," +
    "reported_by" +
    ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

    try {

        Connection con =
            DBConnection.connect();

        PreparedStatement pst =
        con.prepareStatement(
                sql,
                Statement.RETURN_GENERATED_KEYS);

        pst.setString(1, item.getCategory());
        pst.setString(2, item.getItemName());
        pst.setString(3, item.getDescription());
        pst.setString(4, item.getColor());
        pst.setString(5, item.getBrandModel());

        pst.setDouble(6, item.getAmount());

        pst.setString(7, item.getUniqueIdentifier());

        pst.setString(8, item.getSurrenderedBy());
        pst.setString(9, item.getSurrenderedStudentId());
        pst.setString(10, item.getStorageLocation());
        pst.setString(11, item.getReceiver());

        pst.setString(12, item.getImagePath());

        pst.setString(13, item.getDateFound());
        pst.setString(14, item.getTimeFound());
        pst.setString(15, item.getLocationFound());
        pst.setString(16, item.getStatus());

        pst.setInt(17, item.getReportedBy());

        int rowsAffected =
        pst.executeUpdate();

if(rowsAffected > 0){

    ResultSet rs =
            pst.getGeneratedKeys();

    if(rs.next()){

        return rs.getInt(1);
    }
}

return -1;

    } catch (Exception e) {

        e.printStackTrace();
        return -1;
    }
}
}
