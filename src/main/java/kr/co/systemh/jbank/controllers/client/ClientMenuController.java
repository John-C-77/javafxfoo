package kr.co.systemh.jbank.controllers.client;

import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import kr.co.systemh.jbank.models.Model;
import kr.co.systemh.jbank.views.ClinetMenuOption;

import java.net.URL;
import java.util.ResourceBundle;

public class ClientMenuController implements Initializable {
    public Button dashboard_btn;
    public Button transaction_btn;
    public Button account_btn;
    public Button profile_btn;
    public Button logout_btn;
    public Button report_btn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        this.addListener();

    }

    private void addListener() {

        this.dashboard_btn.setOnAction((event)->onDashboardView());
        this.transaction_btn.setOnAction((event)->onTransactionView());

        this.account_btn.setOnAction((event)->onAccountsView());

    }

    private void onTransactionView() {

        Model.getInstance().getViewFactory().getClientSelectedMenuItem().setValue(ClinetMenuOption.TRANSACTIONS);


    }

    private void onDashboardView(){

        Model.getInstance().getViewFactory().getClientSelectedMenuItem().setValue(ClinetMenuOption.DASHBOARD);


    }

    private void onAccountsView(){
        Model.getInstance().getViewFactory().getClientSelectedMenuItem().setValue(ClinetMenuOption.ACCOUNTS);
    }



}
