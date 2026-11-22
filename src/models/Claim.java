/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author Lawrenze
 */


public class Claim {

    private int claimId;
    private int itemId;

    private String claimantName;

    private String itemDescription;

    private String dateLost;
    private String timeLost;
    private String locationLost;

    private String claimStatus;
    
    private int approvedBy;
    private String approvedDate;
    
    private byte[] studentIdData;
    private byte[] proofData;

    public Claim() {
    }

    public int getClaimId() {
        return claimId;
    }

    public void setClaimId(int claimId) {
        this.claimId = claimId;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getClaimantName() {
        return claimantName;
    }

    public void setClaimantName(String claimantName) {
        this.claimantName = claimantName;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public String getDateLost() {
        return dateLost;
    }

    public void setDateLost(String dateLost) {
        this.dateLost = dateLost;
    }

    public String getTimeLost() {
        return timeLost;
    }

    public void setTimeLost(String timeLost) {
        this.timeLost = timeLost;
    }

    public String getLocationLost() {
        return locationLost;
    }

    public void setLocationLost(String locationLost) {
        this.locationLost = locationLost;
    }

    public String getClaimStatus() {
        return claimStatus;
    }

    public void setClaimStatus(String claimStatus) {
        this.claimStatus = claimStatus;
    }
    
    public int getApprovedBy() {
    return approvedBy;
}

    public void setApprovedBy(int approvedBy) {
    this.approvedBy = approvedBy;
}

    public String getApprovedDate() {
    return approvedDate;
}

    public void setApprovedDate(String approvedDate) {
    this.approvedDate = approvedDate;
}
    
    public byte[] getStudentIdData() {
    return studentIdData;
}

    public void setStudentIdData(byte[] studentIdData) {
    this.studentIdData = studentIdData;
}

    public byte[] getProofData() {
    return proofData;
}

    public void setProofData(byte[] proofData) {
    this.proofData = proofData;
}
}
