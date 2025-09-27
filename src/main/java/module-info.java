module kr.co.systemh.jbank {
    requires javafx.controls;
    requires javafx.fxml;
    requires de.jensd.fx.glyphs.fontawesome;
    requires java.sql;
    requires org.xerial.sqlitejdbc;


    opens kr.co.systemh.jbank to javafx.fxml;
    exports kr.co.systemh.jbank;

    exports kr.co.systemh.jbank.controllers;
    exports kr.co.systemh.jbank.controllers.admin;
    exports kr.co.systemh.jbank.controllers.client;
    exports kr.co.systemh.jbank.models;
    exports kr.co.systemh.jbank.views;

}