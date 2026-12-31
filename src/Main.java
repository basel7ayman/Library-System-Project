
import java.sql.SQLException;
import java.util.Scanner;

import model.User;
import service.UserService;
import menu.AdminMenu;
import menu.CustomerMenu;
import menu.LibrarianMenu;
import menu.Menu;

public class Main {

  public static void main(String[] args) {

    try (Scanner scanner = new Scanner(System.in)) {

      UserService userService = new UserService();

      int attempts = 3;
      User user = null;

      while (attempts > 0) {

        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        try {
          user = userService.login(username, password);

          if (user != null) {
            System.out.println("\nLogin successful!");
            System.out.println("Welcome " + user.getName());
            break;
          }

          attempts--;
          System.out.println("Invalid credentials or inactive account.");
          System.out.println("Remaining attempts: " + attempts);

        } catch (SQLException e) {
          System.out.println("Database error: " + e.getMessage());
          return;
        }
      }

      if (user == null) {
        System.out.println("Maximum login attempts reached.");
        return;
      }

      Menu menu = switch (user.userRole()) {
        case "CUSTOMER" -> new CustomerMenu(scanner);
        case "LIBRARIAN" -> new LibrarianMenu(scanner);
        case "ADMIN" -> new AdminMenu(scanner);
        default -> null;
      };

      if (menu != null) {
        menu.showMenu(user);
      } else {
        System.out.println("Invalid user role.");
      }
    }
  }
}
