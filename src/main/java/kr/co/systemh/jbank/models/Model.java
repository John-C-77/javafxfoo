package kr.co.systemh.jbank.models;

import kr.co.systemh.jbank.views.AccountType;
import kr.co.systemh.jbank.views.ViewFactory;

import java.sql.ResultSet;
import java.time.LocalDate;

public class Model {

    private  static Model model;
    private  final ViewFactory viewFactory;

    private final  DatabaseDriver databaseDriver;


    private AccountType loginAccountType = AccountType.CLIENT;


    // client data section
    private  Client client;
    private  boolean clientLoginSuccessFlag;


    // admin data section

    public Model() {

        this.viewFactory = new ViewFactory();

        this.databaseDriver = new DatabaseDriver();


        // client data section

        this.clientLoginSuccessFlag = false;

        this.client = new Client("", "", "", null, null, null);


        // admin data section

    }

    public static synchronized Model getInstance() {

        if (Model.model == null) {
            Model.model = new Model();
        }

        return  Model.model;
    }


    public ViewFactory getViewFactory() {
        return viewFactory;
    }

    public DatabaseDriver getDatabaseDriver() {
        return databaseDriver;
    }

    public boolean isClientLoginSuccessFlag() {
        return clientLoginSuccessFlag;
    }

    public void setClientLoginSuccessFlag(boolean clientLoginSuccessFlag) {
        this.clientLoginSuccessFlag = clientLoginSuccessFlag;
    }

    public Client getClient() {
        return client;
    }

    public AccountType getLoginAccountType() {
        return loginAccountType;
    }

    public void setLoginAccountType(AccountType loginAccountType) {
        this.loginAccountType = loginAccountType;
    }

    public void evaluateClientCred(String pAddress, String password) {

        CheckingAccount checkingAccount;
        SavingAccount savingAccount;


        ResultSet resultSet = this.databaseDriver.getClientData(pAddress, password);

        try {
            if (resultSet.isBeforeFirst()) {
                this.client.firstNameProperty().set(resultSet.getString("FirstName"));
                this.client.lastNameProperty().set(resultSet.getString("LastNAme"));
                this.client.payeeAddressProperty().set(resultSet.getString("PayeeAddress"));

                String[] dateParts = resultSet.getString("Date").split("-");

                LocalDate localDate = LocalDate.of(Integer.parseInt(dateParts[0]), Integer.parseInt(dateParts[1]), Integer.parseInt(dateParts[2]));

                this.client.dateCreatedProperty().set(localDate);

//                checkingAccount = null;
//                savingAccount = null;

                this.clientLoginSuccessFlag = true;

            }

        } catch (Exception e) {
            e.printStackTrace();
        }



    }
}
