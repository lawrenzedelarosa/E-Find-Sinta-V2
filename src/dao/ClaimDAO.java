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
import java.sql.ResultSet;
import java.nio.file.Files;
import java.io.File;

public class ClaimDAO {

    public int addClaim(
        Claim claim) {

    String sql =
    "INSERT INTO claims (" +
    "item_id," +
    "claimant_name," +
    "item_description," +
    "date_lost," +
    "time_lost," +
    "location_lost," +
    "claim_status," +
    "approved_by," +
    "approved_date," +
    "student_id_data," +
    "proof_data" +
    ") VALUES (?,?,?,?,?,?,?,?,?,?,?)";

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(
                        sql,
                        java.sql.Statement.RETURN_GENERATED_KEYS);

        pst.setInt(
                1,
                claim.getItemId());

        pst.setString(
                2,
                claim.getClaimantName());

        pst.setString(
                3,
                claim.getItemDescription());

        pst.setString(
                4,
                claim.getDateLost());

        pst.setString(
                5,
                claim.getTimeLost());

        pst.setString(
                6,
                claim.getLocationLost());

        pst.setString(
                7,
                claim.getClaimStatus());

        pst.setInt(
                8,
                claim.getApprovedBy());

        pst.setString(
                9,
                claim.getApprovedDate());

        pst.setBytes(
                10,
                claim.getStudentIdData());

        pst.setBytes(
                11,
                claim.getProofData());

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
    
    public int getClaimsToday() {

    String sql =
            "SELECT COUNT(*) " +
            "FROM claims " +
            "WHERE DATE(created_at) = CURDATE()";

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
    
    public boolean updateClaim(Claim claim) {

    String sql =
        "UPDATE claims SET " +
        "claimant_name = ?, " +
        "item_description = ?, " +
        "date_lost = ?, " +
        "time_lost = ?, " +
        "location_lost = ? ," +
        "student_id_data = ? ," +
        "proof_data = ?" +
        "WHERE claim_id = ?";

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1,
                claim.getClaimantName());

        pst.setString(2,
                claim.getItemDescription());

        pst.setString(3,
                claim.getDateLost());

        pst.setString(4,
                claim.getTimeLost());

        pst.setString(5,
        claim.getLocationLost());

        pst.setBytes(6,
                claim.getStudentIdData());

        pst.setBytes(7,
                claim.getProofData());

        pst.setInt(8,
                claim.getClaimId());

        return pst.executeUpdate() > 0;

    } catch(Exception e) {

        e.printStackTrace();
        return false;
    }
}
    
    public boolean deleteClaim(
        int claimId) {

    String sql =
            "DELETE FROM claims " +
            "WHERE claim_id = ?";

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setInt(1, claimId);

        return pst.executeUpdate() > 0;

    } catch(Exception e) {

        e.printStackTrace();
        return false;
    }
}
    
    public Claim getClaimByItemId(
        int itemId) {

    String sql =
            "SELECT * FROM claims " +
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

            Claim claim =
                    new Claim();

            claim.setClaimId(
                    rs.getInt("claim_id"));

            claim.setItemId(
                    rs.getInt("item_id"));

            claim.setClaimantName(
                    rs.getString("claimant_name"));

            claim.setItemDescription(
                    rs.getString("item_description"));

            claim.setDateLost(
                    rs.getString("date_lost"));

            claim.setTimeLost(
                    rs.getString("time_lost"));

            claim.setLocationLost(
                    rs.getString("location_lost"));

            claim.setClaimStatus(
                    rs.getString("claim_status"));
            
            claim.setApprovedBy(
                    rs.getInt("approved_by"));

            claim.setApprovedDate(
                    rs.getString("approved_date"));
            
            claim.setStudentIdData(
                    rs.getBytes(
                            "student_id_data"));

            claim.setProofData(
                    rs.getBytes(
                            "proof_data"));

            return claim;
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return null;
}
    
    

}
