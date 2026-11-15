/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author Lawrenze
 */
import dao.ItemDAO;
import models.Item;
public class TestDAO {
    
    public static void main(String[] args) {

        Item item = new Item();

        item.setCategory("Electronics");
        item.setItemName("iPhone 13");
        item.setDescription("Black iPhone");
        item.setColor("Black");
        item.setBrandModel("Apple");
        item.setSurrenderedBy("Juan Cruz");
        item.setSurrenderedStudentId("2024-12345");
        item.setStorageLocation("OSA Office");
        item.setReceiver("Lawrenze");
        item.setDateFound("2026-11-15");
        item.setTimeFound("10:00:00");
        item.setLocationFound("Library");
        item.setStatus("Found");

        // Use an existing user_id from your users table
        item.setReportedBy(1);

        ItemDAO dao = new ItemDAO();

        boolean success = dao.addItem(item);

        if(success) {
            System.out.println("Item added successfully!");
        } else {
            System.out.println("Failed to add item.");
        }
    }

}
