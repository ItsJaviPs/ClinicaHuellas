module cesur.dam.huellas {
    requires javafx.controls;
    requires javafx.fxml;

    opens cesur.dam.huellas to javafx.fxml;
    opens cesur.dam.huellas.controllers to javafx.fxml;
    opens cesur.dam.huellas.models to javafx.base;

    exports cesur.dam.huellas;
}
