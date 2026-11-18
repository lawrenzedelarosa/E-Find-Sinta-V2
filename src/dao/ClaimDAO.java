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
import models.Claim;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ClaimDAO {

    public boolean addClaim(
            Claim claim) {

        String sql =
            "INSERT INTO claims (" +
            "item_id," +
            "claimant_name," +
            "student_id_image," +
            "proof_image," +
            "item_description," +
            "date_lost," +
            "time_lost," +
            "location_lost," +
            "claim_status" +
            ") VALUES (?,?,?,?,?,?,?,?,?)";

        try {

            Connection con =
                    DBConnection.connect();

            PreparedStatement pst =
                    con.prepareStatement(sql);

            pst.setInt(
                    1,
                    claim.getItemId());

            pst.setString(
                    2,
                    claim.getClaimantName());

            pst.setString(
                    3,
                    claim.getStudentIdImage());

            pst.setString(
                    4,
                    claim.getProofImage());

            pst.setString(
                    5,
                    claim.getItemDescription());

            pst.setString(
                    6,
                    claim.getDateLost());

            pst.setString(
                    7,
                    claim.getTimeLost());

            pst.setString(
                    8,
                    claim.getLocationLost());

            pst.setString(
                    9,
                    claim.getClaimStatus());

            return pst.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}
