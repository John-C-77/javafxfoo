package kr.co.systemh.jbank.controllers.admin;

import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import kr.co.systemh.jbank.models.Model;
import kr.co.systemh.jbank.views.AdminMenuOption;

import java.net.URL;
import java.util.ResourceBundle;

public class AdminMenuController implements Initializable {
    public Button create_client_btn;
    public Button clients_btn;
    public Button deposit_btn;
    public Button logout_btn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        this.addListeners();

    }

    private void addListeners() {

//        Model.getInstance().getViewFactory().getAdminSelectedMenuItemProperty().set(AdminMenuOption.CREATE_CLIENT);

        this.create_client_btn.setOnAction((event)->this.OnCreateClient());
        this.clients_btn.setOnAction((event)->this.OnClients());
        this.deposit_btn.setOnAction(event->this.OnDeposit());
    }


    private void OnCreateClient()
    {
        Model.getInstance().getViewFactory().getAdminSelectedMenuItemProperty().set(AdminMenuOption.CREATE_CLIENT);
    }

    private  void OnClients()
    {
        Model.getInstance().getViewFactory().getAdminSelectedMenuItemProperty().set(AdminMenuOption.CLIENTS);
    }

    private  void OnDeposit()
    {
        Model.getInstance().getViewFactory().getAdminSelectedMenuItemProperty().set(AdminMenuOption.DEPOSIT);
    }
}
