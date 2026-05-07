package bd.edu.seu.taskmanager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.Locale;
import java.util.ResourceBundle;

public class TaskManagerController implements Initializable {

    @FXML
    private ListView<String> taskListView;

    @FXML
    private TextField taskTextFeild;

    @FXML
    public Label welcomeText;


     ObservableList<String> taskList = FXCollections.observableArrayList();


    @FXML
    void setAddAction(ActionEvent event) {
         String taskname = taskTextFeild.getText();
         if(!taskname.isEmpty()) {
             taskList.add(taskname);
             taskTextFeild.clear();
         }
    }

    @FXML
    void setDeleteAction(ActionEvent event) {
        String selected = taskListView.getSelectionModel().getSelectedItem();
        if(!selected.isEmpty()) {
             taskList.remove(selected);
             taskTextFeild.clear();
         }
    }

    @FXML
    public void setLogoutButtonAction() {
        HelloApplication.changeSecne("login");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        welcomeText.setText(HelloApplication.loggedmassage);
        taskListView.setItems(taskList);
    }
}
