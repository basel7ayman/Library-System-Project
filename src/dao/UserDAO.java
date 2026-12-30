package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.User;
import model.Admin;
import model.Librarian;
import model.Customer;

public class UserDAO {
  public boolean addUser(User user) throws SQLException {
    String sql = """
        INSERT INTO users (name, phone, username, password_hash, role)
        VALUES (?, ?, ?, ?, ?)
        """;

    try (Connection connection = DBConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)) {

      statement.setString(1, user.getName());
      statement.setString(2, user.getPhone());
      statement.setString(3, user.getUsername());
      statement.setString(4, user.getPasswordHash());
      statement.setString(5, user.userRole());

      return statement.executeUpdate() == 1;
    }
  }

  public User findUserByUsername(String username) throws SQLException{
    
  }
}
