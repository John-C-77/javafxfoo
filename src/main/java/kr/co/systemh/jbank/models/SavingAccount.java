package kr.co.systemh.jbank.models;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class SavingAccount extends Account{


    private  final DoubleProperty withdrawalLimit;

    public SavingAccount(String owner, String accountNumber, double balance, double wLimit) {
        super(owner, accountNumber, balance);

        this.withdrawalLimit = new SimpleDoubleProperty(this, "WithdrawalLimit", wLimit);
    }


    public DoubleProperty withdrawalLimitProperty() {
        return withdrawalLimit;
    }
}
