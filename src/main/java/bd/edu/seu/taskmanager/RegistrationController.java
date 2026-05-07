package bd.edu.seu.taskmanager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class RegistrationController {

    @FXML
    public TextField nameFeild;

    @FXML
    public PasswordField passwordFeild;

    @FXML
    void setSubmitButtonAction(ActionEvent event) {
         String name = nameFeild.getText();
         String password = passwordFeild.getText();

         User user = new User(name,password);
         HelloApplication.userList.add(user);
         IO.println(name + " " + password);

         nameFeild.clear();
         passwordFeild.clear();
    }

    @FXML
    void setLoginLabelAction(MouseEvent event) {
        HelloApplication.changeSecne("login");
    }

}
