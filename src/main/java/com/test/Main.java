package com.test;

import java.sql.Connection;
import java.sql.DriverManager;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
      try {
          Connection con = DriverManager .getConnection(
                   "jdbc:mysql://Localhost:33060/test_db?useSSL=falsesallowPublicKeyRetrieval=true",
                  "testuser",  "testtest");
          IO.println("Successful Connection");
      }catch (Exception e){
          e.printStackTrace();
      }
      }
}
