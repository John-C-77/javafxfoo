package kr.co.systemh.jbank.views;

import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;
import kr.co.systemh.jbank.controllers.client.TransactionCellController;
import kr.co.systemh.jbank.models.Transaction;

public class TransactionCellFactory extends ListCell<Transaction> {

    @Override
    protected void updateItem(Transaction transaction, boolean empty) {
        super.updateItem(transaction, empty);

        if(empty){

            super.setText(null);
            super.setGraphic(null);
        }
        else{

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/client/transactioncell.fxml"));

            TransactionCellController controller = new TransactionCellController(transaction);

            loader.setController(controller);

            super.setText(null);

            try{

                super.setGraphic(loader.load());

            }catch (Exception e){
                e.printStackTrace();
            }


        }

    }
}
