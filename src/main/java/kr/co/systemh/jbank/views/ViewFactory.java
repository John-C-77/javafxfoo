package kr.co.systemh.jbank.views;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import kr.co.systemh.jbank.controllers.admin.AdminController;
import kr.co.systemh.jbank.controllers.client.ClientController;

public class ViewFactory {



    // account type

    private AccountType accountType;

    // client

    private  final ObjectProperty<ClinetMenuOption> clientSelectedMenuItem;

    private AnchorPane dashboardView;

    private AnchorPane tansactionsView;

    private AnchorPane accountsView;




    // admin view

    private  final ObjectProperty<AdminMenuOption> adminSelectedMenuItem;

    private  AnchorPane createClientView;

    private  AnchorPane clientsVew;

    private AnchorPane depositView;


    // constructor
    public ViewFactory() {

        this.accountType = AccountType.CLIENT;

        this.clientSelectedMenuItem = new SimpleObjectProperty<>();

        this.adminSelectedMenuItem = new SimpleObjectProperty<>();
    }


    public ObjectProperty<ClinetMenuOption> getClientSelectedMenuItem() {
        return clientSelectedMenuItem;
    }


    // client view section

    public AnchorPane getDashboardView() {
        if (this.dashboardView == null) {
            try {
                this.dashboardView = new FXMLLoader(getClass().getResource("/fxml/client/dashboard.fxml")).load();
            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        return this.dashboardView;
    }

    public AnchorPane getTansactionsView() {

        if (this.tansactionsView == null) {
            try {
                this.tansactionsView = new FXMLLoader(getClass().getResource("/fxml/client/transactions.fxml")).load();
            } catch (Exception e) {
                e.printStackTrace();

            }

        }
        return tansactionsView;
    }

    public AnchorPane getAccountsView() {

        if (this.accountsView == null) {
            try {
                this.accountsView = new FXMLLoader(getClass().getResource("/fxml/client/accounts.fxml")).load();
            } catch (Exception e) {
                e.printStackTrace();

            }

        }
        return this.accountsView;
    }



    public void showClientWindow() {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/client/client.fxml"));

        ClientController clientController = new ClientController();

        loader.setController(clientController);

        createStage(loader);
    }


    // admin section

    public  AnchorPane getCreateClientView(){

        if (this.createClientView == null) {

            try {
                this.createClientView = new FXMLLoader(getClass().getResource("/fxml/admin/create_client.fxml")).load();
            } catch (Exception e){
                e.printStackTrace();

            }
        }


        return this.createClientView;

    }

    public void showAdminWindow(){

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/admin/admin.fxml"));

        AdminController adminController = new AdminController();

        loader.setController(adminController);

        createStage(loader);

    }

    public void closeStage(Stage stage) {
        stage.close();
    }

    private void createStage(FXMLLoader loader) {
        Scene scene = null;

        try {
            scene = new Scene(loader.load());
        } catch (Exception e) {
            e.printStackTrace();
        }

        Stage stage = new Stage();

        stage.setScene(scene);

        stage.getIcons().add(new Image(String.valueOf(getClass().getResource("/images/bat_4_org.png"))));

        stage.setResizable(false);

        stage.setTitle("John Bank");

        stage.show();


    }

    public void showLoginWindow() {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));

        createStage(loader);
    }



    public ObjectProperty<AdminMenuOption> getAdminSelectedMenuItemProperty() {
        return this.adminSelectedMenuItem;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public AnchorPane getClientsVew() {


        if(this.clientsVew == null){

            try {
                this.clientsVew = new FXMLLoader(getClass().getResource("/fxml/admin/clients.fxml")).load();
            }catch (Exception e){
                e.printStackTrace();

            }
        }

        return  this.clientsVew;
    }

    public  AnchorPane getDepositView(){
        if(this.depositView == null){

            try {
                this.depositView = new FXMLLoader(getClass().getResource("/fxml/admin/deposit.fxml")).load();

            }catch (Exception e){
                e.printStackTrace();

            }
        }

        return  this.depositView;


    }
}
