package kr.co.systemh.jbank.views;

import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;
import kr.co.systemh.jbank.controllers.admin.ClientCellController;
import kr.co.systemh.jbank.models.Client;

public class ClientCellFactory extends ListCell<Client> {

    @Override
    protected void updateItem(Client client, boolean empty) {
        super.updateItem(client, empty);

        if(empty)
        {
            super.setText(null);
            super.setGraphic(null);
        }else{

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/admin/client_cell.fxml"));

            ClientCellController controller = new ClientCellController(client);

            loader.setController(controller);

            super.setText(null);

            try {
                super.setGraphic(loader.load());
            }catch (Exception e){
                e.printStackTrace();
            }



        }
    }
}
