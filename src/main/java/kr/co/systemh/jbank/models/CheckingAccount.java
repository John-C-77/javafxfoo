package kr.co.systemh.jbank.models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CheckingAccount extends  Account {

    private final IntegerProperty transactionLimit;

    public CheckingAccount(String owner, String accountNumber, double balance, int tlimit) {
        super(owner, accountNumber, balance);

        this.transactionLimit = new SimpleIntegerProperty(this, "TransactionLimit", tlimit);
    }


    public IntegerProperty transactionLimitProperty() {
        return transactionLimit;
    }
}
