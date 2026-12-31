import java.sql.SQLException;

import model.Customer;
import model.User;
import service.UserService;

public class Main {
  public static void main(String[] args) {

    // UserService userService = new UserService();

    // try {
    // Customer customer = new Customer(
    // 0,
    // "Basel",
    // "01007402801",
    // "basel7ayman",
    // null
    // );

    // boolean added = userService.registerCustomer(customer, "123456789");

    // if (added) {
    // System.out.println("User registered successfully!");
    // } else {
    // System.out.println("Registration failed!");
    // }

    // } catch (SQLException e) {
    // e.printStackTrace();
    // }
    // try {
    //   User user = userService.login("basel7ayman", "1234567890");
    //   if (user != null) {
    //     System.out.println("Login successful!");
    //     System.out.println("Welcome " + user.getName());
    //     System.out.println("Username: " + user.getUsername());
    //     System.out.println("Role: " + user.userRole());
    //   } else {
    //     System.out.println("Login failed! Invalid credentials or inactive account.");
    //   }
    // } catch (SQLException e) {
    //   e.printStackTrace();
    // }
  }
}