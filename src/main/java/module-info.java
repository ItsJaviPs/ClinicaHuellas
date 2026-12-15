module cesur.dam.huellas {
    requires javafx.controls;
    requires javafx.fxml;

    opens cesur.dam.huellas to javafx.fxml;

    exports cesur.dam.huellas;
}