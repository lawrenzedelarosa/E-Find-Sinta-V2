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
import models.Donation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DonationDAO {

    public boolean addDonation(
            Donation donation) {

        String sql =
            "INSERT INTO donations (" +
            "item_id," +
            "donation_date," +
            "remarks" +
            ") VALUES (?,?,?)";

        try {

            Connection con =
                    DBConnection.connect();

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setInt(
                    1,
                    donation.getItemId());

            pst.setString(
                    2,
                    donation.getDonationDate());

            pst.setString(
                    3,
                    donation.getRemarks());

            return pst.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
            return false;
        }
    }
    
    public Donation getDonationByItemId(
        int itemId) {

    String sql =
            "SELECT * FROM donations " +
            "WHERE item_id = ?";

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setInt(1, itemId);

        ResultSet rs =
                pst.executeQuery();

        if(rs.next()) {

            Donation donation =
                    new Donation();

            donation.setDonationId(
                    rs.getInt("donation_id"));

            donation.setItemId(
                    rs.getInt("item_id"));

            donation.setDonationDate(
                    rs.getString("donation_date"));

            donation.setRemarks(
                    rs.getString("remarks"));

            return donation;
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return null;
}
    
    public boolean deleteDonate(
        int donationId) {

    String sql =
            "DELETE FROM donations " +
            "WHERE donation_id = ?";

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setInt(1, donationId);

        return pst.executeUpdate() > 0;

    } catch(Exception e) {

        e.printStackTrace();
        return false;
    }
}
    
    
}
    
    

