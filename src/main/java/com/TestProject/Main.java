package com.TestProject;

import java.sql.Connection;
import java.sql.DriverManager;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public Connection getConnneciton() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", "");
            IO.println("Database Connected");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }

    static void main() {
        Main main = new Main();
        Connection conn = main.getConnneciton();

        try {
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}