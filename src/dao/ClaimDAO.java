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
    "claim_status," +
    "approved_by," +
    "approved_date" +
    ") VALUES (?,?,?,?,?,?,?,?,?,?,?)";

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
            
            pst.setInt(
                    10,
                    claim.getApprovedBy());

            pst.setString(
                    11,
                    claim.getApprovedDate());

            return pst.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
            return false;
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
        "student_id_image = ?, " +
        "proof_image = ?, " +
        "item_description = ?, " +
        "date_lost = ?, " +
        "time_lost = ?, " +
        "location_lost = ? " +
        "WHERE claim_id = ?";

    try {

        Connection con =
                DBConnection.connect();

        PreparedStatement pst =
                con.prepareStatement(sql);

        pst.setString(1,
                claim.getClaimantName());

        pst.setString(2,
                claim.getStudentIdImage());

        pst.setString(3,
                claim.getProofImage());

        pst.setString(4,
                claim.getItemDescription());

        pst.setString(5,
                claim.getDateLost());

        pst.setString(6,
                claim.getTimeLost());

        pst.setString(7,
                claim.getLocationLost());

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

            claim.setStudentIdImage(
                    rs.getString("student_id_image"));

            claim.setProofImage(
                    rs.getString("proof_image"));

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

            return claim;
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return null;
}

}
