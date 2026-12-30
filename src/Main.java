import java.util.List;
import java.sql.SQLException;

import model.Book;
import model.Item;
import dao.ItemDAO;

public class Main {
  public static void main(String[] args) {
    ItemDAO items = new ItemDAO();

    try {
      Book book = new Book( "Clean Code2", 5);

      boolean added = items.addItem(book);

      System.out.println("Book added: " + added);

    } catch (SQLException e) {
      e.printStackTrace();
    }

    try {
      System.out.println("Fetching items...");

      List<Item> itemsarr = items.getAllItems();

      System.out.println("Items found: " + itemsarr.size());

      for (Item item : itemsarr) {
        System.out.println(item.getId() + " | "
            + item.getTitle() + " | "
            + item.getItemType() + " | "
            + item.getTotalCopies() + " | "
            + item.getAvailableCopies());
      }

    } catch (SQLException e) {
      e.printStackTrace();
    }
  }
}
