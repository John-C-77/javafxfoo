package kr.co.systemh.jbank;

import javafx.application.Application;

import javafx.stage.Stage;
import kr.co.systemh.jbank.models.Model;


public class App extends Application {

    @Override
    public void start(Stage stage)  {

//        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
//
//        Scene scene = new Scene(fxmlLoader.load());
//
//        stage.setScene(scene);
//
//        stage.show();

//        ViewFactory viewFactory = new ViewFactory();
//
//        viewFactory.showLoginWindow();


        Model.getInstance().getViewFactory().showLoginWindow();

    }
}
