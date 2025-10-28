package dao;

import java.sql.*;

public class DBConnection {
 static Connection conn;
 public static Connection getConn() {
  try {
   if(conn == null) {
    Class.forName("com.mysql.jdbc.Driver");
    conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlinequiz", "root", "");
   }
  } catch (ClassNotFoundException e) {
   e.printStackTrace();
  } catch (SQLException e) {
   e.printStackTrace();
  }
  return conn;
 }
}