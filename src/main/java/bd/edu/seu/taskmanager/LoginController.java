package bd.edu.seu.taskmanager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class LoginController {

    @FXML
    public TextField nameTextFeild;

    @FXML
    public PasswordField passwordTextFeild;

    @FXML
    void setLoginAction(ActionEvent event) {
         String name = nameTextFeild.getText();
         String password = passwordTextFeild.getText();
         HelloApplication.loggedmassage = name ;

         for(User user : HelloApplication.userList){
             IO.println(name + " " + password);

             if(user.getPassword().equals(password) && user.getUsername().equals(name)){
                  HelloApplication.changeSecne("taskmanager");
                  return;
              }
         }
         Alert alert = new Alert(Alert.AlertType.ERROR);
         alert.setTitle("Error");
         alert.setContentText("Username and password mismatch");
         alert.show();


    }

    @FXML
    void setRegisterLabelAction(MouseEvent event) {
          HelloApplication.changeSecne("registration");
    }

}
