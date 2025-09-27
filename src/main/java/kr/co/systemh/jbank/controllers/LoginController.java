package kr.co.systemh.jbank.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import kr.co.systemh.jbank.models.Model;
import kr.co.systemh.jbank.views.AccountType;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginController  implements Initializable {
    public ChoiceBox<AccountType> acc_selector;
    public Label payee_address_lbl;
    public TextField payee_address_fld;
    public TextField password_fld;
    public Button login_btn;
    public Label error_lbl;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        this.acc_selector.setItems(FXCollections.observableArrayList(AccountType.ADMIN, AccountType.CLIENT));


        this.acc_selector.setValue(Model.getInstance().getViewFactory().getAccountType());

        this.acc_selector.valueProperty().addListener(observable -> {

            Model.getInstance().getViewFactory().setAccountType(this.acc_selector.getValue());


        });


        this.login_btn.setOnAction(event-> onLogin());

    }

    private void onLogin() {


        Stage stage = (Stage) this.error_lbl.getScene().getWindow();

//        Model.getInstance().getViewFactory().closeStage(stage);
//        Model.getInstance().getViewFactory().showClientWindow();

        if (Model.getInstance().getViewFactory().getAccountType() == AccountType.CLIENT) {

//            Model.getInstance().getViewFactory().showClientWindow();

            // evaluate client login credentials
            Model.getInstance().evaluateClientCred(this.payee_address_fld.getText(), this.password_fld.getText());

            if (Model.getInstance().isClientLoginSuccessFlag()) {
                Model.getInstance().getViewFactory().showClientWindow();

                // close the login stage
                Model.getInstance().getViewFactory().closeStage(stage);

            }else{
                this.payee_address_fld.setText("");
                this.password_fld.setText("");
                this.error_lbl.setText("no such login credentials");
            }

        }else{

            Model.getInstance().getViewFactory().showAdminWindow();

        }

    }
}
