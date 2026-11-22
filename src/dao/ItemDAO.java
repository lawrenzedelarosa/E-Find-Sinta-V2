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
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.Statement;

import java.io.File;
import java.nio.file.Files;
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
    "date_found," +
    "time_found," +
    "location_found," +
    "status," +
    "reported_by," +
    "image_data" +
    ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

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

        pst.setString(12, item.getDateFound());
        pst.setString(13, item.getTimeFound());
        pst.setString(14, item.getLocationFound());
        pst.setString(15, item.getStatus());

        pst.setInt(16, item.getReportedBy());
        
        pst.setBytes(17, item.getImageData());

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
    
    public ArrayList<Item> getItemsByCategory(
        String category) {

    ArrayList<Item> items =
            new ArrayList<>();

    String sql =
            "SELECT * FROM items " +
            "WHERE category = ? " +
            "AND status = 'Found'";

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1, category);

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()) {

    Item item =
            new Item();

    item.setItemId(
            rs.getInt("item_id"));

    item.setCategory(
            rs.getString("category"));

    item.setItemName(
            rs.getString("item_name"));

    item.setDescription(
            rs.getString("description"));

    item.setColor(
            rs.getString("color"));

    item.setBrandModel(
            rs.getString("brand_model"));

    item.setAmount(
            rs.getDouble("amount"));

    item.setUniqueIdentifier(
            rs.getString("unique_identifier"));

    item.setSurrenderedBy(
            rs.getString("surrendered_by"));

    item.setSurrenderedStudentId(
            rs.getString(
                    "surrendered_student_id"));

    item.setStorageLocation(
            rs.getString("storage_location"));

    item.setReceiver(
            rs.getString("receiver"));

    item.setDateFound(
            rs.getString("date_found"));

    item.setTimeFound(
            rs.getString("time_found"));

    item.setLocationFound(
            rs.getString("location_found"));

    item.setStatus(
            rs.getString("status"));

    item.setReportedBy(
            rs.getInt("reported_by"));
    
    item.setImageData(
        rs.getBytes(
                "image_data"));

    items.add(item);
}

    } catch(Exception e) {

        e.printStackTrace();
    }

    return items;
}
    
    public ArrayList<Item> getDonationItems() {

    ArrayList<Item> items =
            new ArrayList<>();

    String sql =
    "SELECT * FROM items " +
    "WHERE status <> 'Claimed' " +
    "AND DATEDIFF(CURDATE(), date_found) >= 105";

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()) {

            Item item =
                    new Item();

            item.setItemId(
                    rs.getInt("item_id"));

            item.setCategory(
                    rs.getString("category"));
            
            item.setStorageLocation(
                    rs.getString("storage_location"));

            item.setItemName(
                    rs.getString("item_name"));

            item.setDescription(
                    rs.getString("description"));

            item.setDateFound(
                    rs.getString("date_found"));

            item.setStatus(
                    rs.getString("status"));
            
            item.setImageData(
            rs.getBytes(
                "image_data"));

            items.add(item);
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return items;
}
    
    public ArrayList<Item> getClaimedItems() {

    ArrayList<Item> items =
            new ArrayList<>();

    String sql =
    "SELECT * FROM items " +
    "WHERE status = 'Claimed' ";
    

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()) {

            Item item =
                    new Item();

            item.setItemId(
                    rs.getInt("item_id"));

            item.setCategory(
                    rs.getString("category"));
            
            item.setStorageLocation(
                    rs.getString("storage_location"));

            item.setItemName(
                    rs.getString("item_name"));

            item.setDescription(
                    rs.getString("description"));

            item.setDateFound(
                    rs.getString("date_found"));

            item.setStatus(
                    rs.getString("status"));
            
            item.setImageData(
            rs.getBytes(
                "image_data"));

            items.add(item);
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return items;
}
    
    public boolean updateItem(Item item) {

    String sql =
        "UPDATE items SET " +
        "item_name = ?, " +
        "description = ?, " +
        "category = ?, " +
        "color = ?, " +
        "brand_model = ?, " +
        "amount = ?, " +
        "unique_identifier = ?, " +
        "surrendered_by = ?, " +
        "surrendered_student_id = ?, " +
        "storage_location = ?, " +
        "date_found = ?, " +
        "time_found = ?, " +
        "location_found = ?, " +
        "image_data = ? " +
        "WHERE item_id = ?";

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1, item.getItemName());
        pst.setString(2, item.getDescription());
        pst.setString(3, item.getCategory());
        pst.setString(4, item.getColor());
        pst.setString(5, item.getBrandModel());

        pst.setDouble(6, item.getAmount());

        pst.setString(7, item.getUniqueIdentifier());
        pst.setString(8, item.getSurrenderedBy());
        pst.setString(9, item.getSurrenderedStudentId());
        pst.setString(10, item.getStorageLocation());

        pst.setString(11, item.getDateFound());
        pst.setString(12, item.getTimeFound());
        pst.setString(13, item.getLocationFound());

        pst.setBytes(14, item.getImageData());

        pst.setInt(15, item.getItemId());

        return pst.executeUpdate() > 0;

    } catch(Exception e) {

        e.printStackTrace();
        return false;
    }
}
    
    public boolean deleteItem(
        int itemId) {

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst1 =
                con.prepareStatement(
                        "DELETE FROM sinta_points WHERE item_id = ?");

        pst1.setInt(1, itemId);

        pst1.executeUpdate();

        PreparedStatement pst2 =
                con.prepareStatement(
                        "DELETE FROM claims WHERE item_id = ?");

        pst2.setInt(1, itemId);

        pst2.executeUpdate();

        PreparedStatement pst3 =
                con.prepareStatement(
                        "DELETE FROM donations WHERE item_id = ?");

        pst3.setInt(1, itemId);

        pst3.executeUpdate();

        PreparedStatement pst4 =
                con.prepareStatement(
                        "DELETE FROM items WHERE item_id = ?");

        pst4.setInt(1, itemId);

        return pst4.executeUpdate() > 0;

    } catch(Exception e) {

        e.printStackTrace();
        return false;
    }
}
    
    public boolean updateItemStatus(
        int itemId,
        String status) {

    String sql =
            "UPDATE items " +
            "SET status = ? " +
            "WHERE item_id = ?";

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(
                1,
                status);

        pst.setInt(
                2,
                itemId);

        return pst.executeUpdate() > 0;

    } catch(Exception e) {

        e.printStackTrace();
        return false;
    }
}
    
    public int getTotalClaimedItems() {

    String sql =
            "SELECT COUNT(*) " +
            "FROM items " +
            "WHERE status = 'Claimed'";

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        if(rs.next()) {

            return rs.getInt(1);
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return 0;
}
    
    public int getActiveFoundReports() {

    String sql =
            "SELECT COUNT(*) " +
            "FROM items " +
            "WHERE status = 'Found'";

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        if(rs.next()) {

            return rs.getInt(1);
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return 0;
}
    
    public int getTotalDonatedItems() {

    String sql =
            "SELECT COUNT(*) " +
            "FROM items " +
            "WHERE status = 'Donated'";

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        ResultSet rs =
                pst.executeQuery();

        if(rs.next()) {

            return rs.getInt(1);
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return 0;
}
    
    public ArrayList<Item> searchClaimItems(
        String category,
        String keyword){

    ArrayList<Item> items =
            new ArrayList<>();

            String sql =
            "SELECT * FROM items " +
            "WHERE category = ? " +
            "AND status = 'Found' " +
            "AND item_name LIKE ?";

    try {
        
        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1, category);

        pst.setString(
        2,
        "%" + keyword + "%");

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()) {

            Item item =
                    new Item();

            item.setItemId(
                    rs.getInt("item_id"));

            item.setCategory(
                    rs.getString("category"));

            item.setItemName(
                    rs.getString("item_name"));

            item.setDescription(
                    rs.getString("description"));

            item.setDateFound(
                    rs.getString("date_found"));

            item.setStatus(
                    rs.getString("status"));
            
            item.setImageData(
            rs.getBytes(
                "image_data"));

            items.add(item);
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return items;
}
    
    public ArrayList<Item> searchClaimedItems(
        String keyword){

    ArrayList<Item> items =
            new ArrayList<>();

            String sql =
            "SELECT * FROM items " +
            "WHERE status = 'Claimed' " +
            "AND item_name LIKE ?";

    try {
        
        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        

        pst.setString(
        1,
        "%" + keyword + "%");

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()) {

            Item item =
                    new Item();

            item.setItemId(
                    rs.getInt("item_id"));

            item.setCategory(
                    rs.getString("category"));

            item.setItemName(
                    rs.getString("item_name"));

            item.setDescription(
                    rs.getString("description"));

            item.setDateFound(
                    rs.getString("date_found"));

            item.setStatus(
                    rs.getString("status"));
            
            item.setImageData(
            rs.getBytes(
                "image_data"));

            items.add(item);
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return items;
}
    
    public ArrayList<Item> searchDonationItems(
        String keyword){

    ArrayList<Item> items =
            new ArrayList<>();

            String sql =
            "SELECT * FROM items " +
            "WHERE status = 'Found' " +
            "AND DATEDIFF(CURDATE(), date_found) >= 105 " +
            "AND item_name LIKE ?";
            
    

    try {
        
        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        

        pst.setString(
        1,
        "%" + keyword + "%");

        ResultSet rs =
                pst.executeQuery();

        while(rs.next()) {

            Item item =
                    new Item();

            item.setItemId(
                    rs.getInt("item_id"));

            item.setCategory(
                    rs.getString("category"));

            item.setItemName(
                    rs.getString("item_name"));

            item.setDescription(
                    rs.getString("description"));

            item.setDateFound(
                    rs.getString("date_found"));

            item.setStatus(
                    rs.getString("status"));
            
            item.setImageData(
            rs.getBytes(
                "image_data"));

            items.add(item);
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return items;
}
        
    
}

