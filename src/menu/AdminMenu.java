
package menu;

import model.Book;
import model.DVD;
import model.Item;
import model.Magazine;
import model.User;
import service.AdminService;
import service.ItemService;
import service.UserService;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class AdminMenu extends Menu {

  private final Scanner scanner;
  private final AdminService adminService;
  private final ItemService itemService;
  private final UserService userService;

  public AdminMenu(Scanner scanner) {
    this.scanner = scanner;
    this.adminService = new AdminService();
    this.itemService = new ItemService();
    this.userService = new UserService();
  }

  @Override
  public void showMenu(User user) {

    int choice;

    do {
      System.out.println("\n========== ADMIN MENU ==========");
      System.out.println("1. View All Items");
      System.out.println("2. Add Item");
      System.out.println("3. Remove Item");
      System.out.println("4. View All Users");
      System.out.println("5. Activate / Deactivate User");
      System.out.println("6. Delete User");
      System.out.println("7. View Item Type Settings");
      System.out.println("8. Update Item Type Settings");
      System.out.println("9. View Item Statistics");
      System.out.println("10. View Loan Statistics");
      System.out.println("11. View Fine Statistics");
      System.out.println("0. Logout");
      System.out.print("Choose an option: ");

      choice = readInt();

      try {
        switch (choice) {
          case 1 -> viewAllItems();
          case 2 -> addItem();
          case 3 -> removeItem();
          case 4 -> viewAllUsers();
          case 5 -> updateUserStatus(user);
          case 6 -> deleteUser(user);
          case 7 -> viewItemTypeSettings(user);
          case 8 -> updateItemTypeSettings(user);
          case 9 -> viewItemStatistics(user);
          case 10 -> viewLoanStatistics(user);
          case 11 -> viewFineStatistics(user);
          case 0 -> System.out.println("Logging out...");
          default -> System.out.println("Invalid option.");
        }

      } catch (SQLException e) {
        System.out.println("Database error: " + e.getMessage());

      } catch (IllegalArgumentException | IllegalStateException e) {
        System.out.println("Operation failed: " + e.getMessage());
      }

    } while (choice != 0);
  }

  private void viewAllItems() throws SQLException {

    List<Item> items = itemService.getAllItems();

    if (items.isEmpty()) {
      System.out.println("No items found.");
      return;
    }

    System.out.println("\n========== ALL ITEMS ==========");

    for (Item item : items) {
      displayItem(item);
    }
  }

  private void addItem() throws SQLException {

    System.out.print("Enter item title: ");
    String title = scanner.nextLine();

    System.out.println("Select item type:");
    System.out.println("1. Book");
    System.out.println("2. Magazine");
    System.out.println("3. DVD");
    System.out.print("Choose type: ");

    int typeChoice = readInt();

    System.out.print("Enter total copies: ");
    int totalCopies = readInt();

    Item item;

    switch (typeChoice) {
      case 1 -> item = new Book(title, totalCopies);
      case 2 -> item = new Magazine(title, totalCopies);
      case 3 -> item = new DVD(title, totalCopies);
      default -> {
        System.out.println("Invalid item type.");
        return;
      }
    }

    boolean added = itemService.addItem(item);

    if (added) {
      System.out.println("Item added successfully.");
    } else {
      System.out.println("Failed to add item.");
    }
  }

  private void removeItem() throws SQLException {

    System.out.print("Enter item ID: ");
    int itemId = readInt();

    boolean removed = itemService.removeItem(itemId);

    if (removed) {
      System.out.println("Item removed successfully.");
    } else {
      System.out.println("Item could not be removed.");
    }
  }

  private void viewAllUsers() throws SQLException {

    List<User> users = userService.getAllUsers();

    if (users.isEmpty()) {
      System.out.println("No users found.");
      return;
    }

    System.out.println("\n========== ALL USERS ==========");

    for (User user : users) {

      System.out.println("\nUser ID: " + user.getId());
      System.out.println("Name: " + user.getName());
      System.out.println("Phone: " + user.getPhone());
      System.out.println("Username: " + user.getUsername());
      System.out.println("Role: " + user.userRole());
      System.out.println("Status: "
          + (user.isActive() ? "Active" : "Inactive"));
      System.out.println("-----------------------------");
    }
  }

  private void updateUserStatus(User admin) throws SQLException {

    System.out.print("Enter user ID: ");
    int userId = readInt();

    System.out.println("1. Activate");
    System.out.println("2. Deactivate");
    System.out.print("Choose an option: ");

    int statusChoice = readInt();

    boolean active;

    switch (statusChoice) {
      case 1 -> active = true;
      case 2 -> active = false;
      default -> {
        System.out.println("Invalid option.");
        return;
      }
    }

    boolean updated = adminService.updateUserStatus(
        admin.getId(),
        userId,
        active);

    if (updated) {
      System.out.println("User status updated successfully.");
    } else {
      System.out.println("User status could not be updated.");
    }
  }

  private void deleteUser(User admin) throws SQLException {

    System.out.print("Enter user ID: ");
    int userId = readInt();

    System.out.print("Are you sure you want to delete this user? (yes/no): ");
    String confirmation = scanner.nextLine().trim();

    if (!confirmation.equalsIgnoreCase("yes")) {
      System.out.println("Deletion cancelled.");
      return;
    }

    boolean deleted = adminService.deleteUser(
        admin.getId(),
        userId);

    if (deleted) {
      System.out.println("User deleted successfully.");
    } else {
      System.out.println("User could not be deleted.");
    }
  }

  private void viewItemTypeSettings(User admin) throws SQLException {

    Map<String, Integer> settings = adminService.getItemTypeSettings(admin.getId());

    System.out.println("\n========== ITEM TYPE SETTINGS ==========");

    for (String type : List.of("BOOK", "MAGAZINE", "DVD")) {

      System.out.println("\nType: " + type);

      System.out.println(
          "Loan Period: "
              + settings.get(type + "_LOAN_PERIOD")
              + " days");

      System.out.println(
          "Daily Fine: "
              + settings.get(type + "_DAILY_FINE")
              + " EGP");
    }
  }

  private void updateItemTypeSettings(User admin) throws SQLException {

    System.out.println("Select item type:");
    System.out.println("1. Book");
    System.out.println("2. Magazine");
    System.out.println("3. DVD");
    System.out.print("Choose type: ");

    int typeChoice = readInt();

    String itemType;

    switch (typeChoice) {
      case 1 -> itemType = "BOOK";
      case 2 -> itemType = "MAGAZINE";
      case 3 -> itemType = "DVD";
      default -> {
        System.out.println("Invalid item type.");
        return;
      }
    }

    System.out.print("Enter new loan period in days: ");
    int loanPeriodDays = readInt();

    System.out.print("Enter new daily fine in EGP: ");
    int dailyFine = readInt();

    boolean updated = adminService.updateItemTypeSettings(
        admin.getId(),
        itemType,
        loanPeriodDays,
        dailyFine);

    if (updated) {
      System.out.println("Item type settings updated successfully.");
    } else {
      System.out.println("Settings could not be updated.");
    }
  }

  private void viewItemStatistics(User admin) throws SQLException {

    Map<String, int[]> statistics = adminService.getItemStatisticsByType(admin.getId());

    System.out.println("\n========== ITEM STATISTICS ==========");

    for (String type : List.of("BOOK", "MAGAZINE", "DVD")) {

      int[] values = statistics.get(type);

      if (values == null) {
        continue;
      }

      System.out.println("\nType: " + type);
      System.out.println("Number of Titles: " + values[0]);
      System.out.println("Total Copies: " + values[1]);
    }
  }

  private void viewLoanStatistics(User admin) throws SQLException {

    Map<String, Integer> statistics = adminService.getLoanStatistics(admin.getId());

    System.out.println("\n========== LOAN STATISTICS ==========");

    System.out.println("Total Loans: "
        + statistics.get("TOTAL"));

    System.out.println("Active Loans: "
        + statistics.get("ACTIVE"));

    System.out.println("Returned Loans: "
        + statistics.get("RETURNED"));

    System.out.println("Overdue Loans: "
        + statistics.get("OVERDUE"));
  }

  private void viewFineStatistics(User admin) throws SQLException {

    Map<String, Long> statistics = adminService.getFineStatistics(admin.getId());

    System.out.println("\n========== FINE STATISTICS ==========");

    System.out.println("Total Fines: "
        + statistics.get("TOTAL_FINES") + " EGP");

    System.out.println("Loans with Fines: "
        + statistics.get("FINED_LOANS"));

    System.out.println("Highest Fine: "
        + statistics.get("HIGHEST_FINE") + " EGP");
  }

  private void displayItem(Item item) {

    System.out.println("\nItem ID: " + item.getId());
    System.out.println("Title: " + item.getTitle());
    System.out.println("Type: " + item.getItemType());
    System.out.println("Total Copies: " + item.getTotalCopies());
    System.out.println("Available Copies: " + item.getAvailableCopies());
    System.out.println("-----------------------------");
  }

  private int readInt() {

    try {
      return Integer.parseInt(scanner.nextLine().trim());

    } catch (NumberFormatException e) {
      return -1;
    }
  }
}
