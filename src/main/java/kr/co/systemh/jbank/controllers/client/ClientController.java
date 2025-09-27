package kr.co.systemh.jbank.controllers.client;

import javafx.fxml.Initializable;
import javafx.scene.layout.BorderPane;
import kr.co.systemh.jbank.models.Model;


import java.net.URL;
import java.util.ResourceBundle;

public class ClientController implements Initializable {


    // what is defferent between controller or id with fxml
    public BorderPane client_parent;




    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


        Model.getInstance().getViewFactory().getClientSelectedMenuItem().addListener((observableValue, oldVal, newVal) -> {
            switch (newVal){
                case  DASHBOARD  -> this.client_parent.setCenter(Model.getInstance().getViewFactory().getTansactionsView());
                case  ACCOUNTS -> this.client_parent.setCenter(Model.getInstance().getViewFactory().getAccountsView());
                default -> this.client_parent.setCenter(Model.getInstance().getViewFactory().getDashboardView());
            }
        });





    }
}
