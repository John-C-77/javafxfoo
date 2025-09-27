package kr.co.systemh.jbank.controllers.admin;

import javafx.fxml.Initializable;
import javafx.scene.layout.BorderPane;
import kr.co.systemh.jbank.models.Model;
import kr.co.systemh.jbank.views.AdminMenuOption;

import java.net.URL;
import java.util.ResourceBundle;

public class AdminController implements Initializable {

    public BorderPane admin_parent;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        Model.getInstance().getViewFactory().getAdminSelectedMenuItemProperty().addListener((observableValue, oldValue, newValue) -> {
            switch (newValue){

                case CLIENTS -> this.admin_parent.setCenter(Model.getInstance().getViewFactory().getClientsVew());

                case  DEPOSIT -> this.admin_parent.setCenter(Model.getInstance().getViewFactory().getDepositView());

                default -> this.admin_parent.setCenter(Model.getInstance().getViewFactory().getCreateClientView());

            }




        } );

    }
}
