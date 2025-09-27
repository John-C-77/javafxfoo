package kr.co.systemh.jbank.views;

import javafx.scene.control.ListCell;
import kr.co.systemh.jbank.models.Transaction;

public class TransactionCellFactory extends ListCell<Transaction> {

    @Override
    protected void updateItem(Transaction transaction, boolean empty) {
        super.updateItem(transaction, empty);

        if(empty){

            super.setText(null);
            super.setGraphic(null);
        }

    }
}
