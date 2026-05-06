package bd.edu.seu.taskmanager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class LoginController {

    @FXML
    private TextField nameTextFeild;

    @FXML
    private PasswordField passwordTextFeild;

    @FXML
    void setLoginAction(ActionEvent event) {
         String name = nameTextFeild.getText();
         String password = passwordTextFeild.getText();
         HelloApplication.loggedmassage = name ;

         if(name.equals("JIHAD") && password.equals("JIHAD10")) {
             HelloApplication.changeSecne("taskmanager");
         }
    }

    @FXML
    void setRegisterLabelAction(MouseEvent event) {

    }

}
