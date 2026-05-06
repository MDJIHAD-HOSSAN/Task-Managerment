module bd.edu.seu.taskmanager {
    requires javafx.controls;
    requires javafx.fxml;


    opens bd.edu.seu.taskmanager to javafx.fxml;
    exports bd.edu.seu.taskmanager;
}