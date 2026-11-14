/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author Lawrenze
 */
import dao.UserDAO;
import models.User;
public class TestDAO {
    
    public static void main(String[] args) {

        UserDAO dao = new UserDAO();

        User user =
                dao.authenticateUser(
                        "ADM001",
                        "12345");

        if (user != null) {

            System.out.println(
                    "Welcome "
                    + user.getFullName());

            System.out.println(
                    "Role: "
                    + user.getRole());

        } else {

            System.out.println(
                    "Invalid Login");
        }
    }

}
