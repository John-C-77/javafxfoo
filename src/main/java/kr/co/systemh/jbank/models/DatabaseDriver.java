package kr.co.systemh.jbank.models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseDriver {

    private Connection conn;

    public  DatabaseDriver(){

        try{
            this.conn = DriverManager.getConnection("jdbc:sqlite:D:/96.교육자료/javafx/testdb/mazebank.db");

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    // client section

    public ResultSet getClientData(String pAddress, String password ) {

        Statement statement;
        ResultSet resultSet = null;

        try {


            statement = this.conn.createStatement();

            resultSet = statement.executeQuery("select * from Clients where PayeeAddress='" + pAddress + "' and Password='" + password + "';");



        } catch (Exception e) {
            e.printStackTrace();
        }

        return resultSet;
    }

    // admin section

    // utility method
}
