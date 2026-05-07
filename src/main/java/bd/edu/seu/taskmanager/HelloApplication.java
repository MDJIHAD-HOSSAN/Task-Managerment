package bd.edu.seu.taskmanager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class HelloApplication extends Application {
    public static Stage  stage;
    public static String  loggedmassage;
    public static ArrayList<User> userList = new ArrayList<>();

    @Override
    public void start(Stage stage) throws IOException {
        this.stage = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Task Management");
        stage.setScene(scene);
        stage.show();
    }

    public static void changeSecne(String name) {
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(name+ ".fxml"));
            Scene scene = new Scene(fxmlLoader.load(),600,400);
            stage.setScene(scene);
        }catch (IOException e) {

        }

    }
}
