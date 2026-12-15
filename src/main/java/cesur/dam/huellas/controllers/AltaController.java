package cesur.dam.huellas.controllers;

import cesur.dam.huellas.dao.MascotaDAO;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class AltaController implements Initializable {

    @FXML
    private TextField txtNombre;
    @FXML
    private ChoiceBox<String> choiceEspecie;
    @FXML
    private DatePicker dateNacimiento;
    @FXML
    private TextField txtDueno;
    @FXML
    private TextField txtTelefono;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        choiceEspecie.setItems(FXCollections.observableArrayList(MascotaDAO.ESPECIES));

        txtTelefono.textProperty().addListener((obs, viejo, nuevo) -> {
            if (!nuevo.matches("\\d*") || nuevo.length() > 9) {
                txtTelefono.setText(viejo);
            }
        });
    }

    @FXML
    private void guardar(ActionEvent event) {
        String nombre = txtNombre.getText().trim();
        String especie = choiceEspecie.getValue();
        LocalDate nacimiento = dateNacimiento.getValue();
        String dueno = txtDueno.getText().trim();
        String telefono = txtTelefono.getText().trim();

        String errores = "";
        if (nombre.isEmpty()) {
            errores += "- El nombre es obligatorio.\n";
        }
        if (especie == null) {
            errores += "- Elige una especie.\n";
        }
        if (dueno.isEmpty()) {
            errores += "- El dueño es obligatorio.\n";
        }
        if (nacimiento != null && nacimiento.isAfter(LocalDate.now())) {
            errores += "- La fecha de nacimiento no puede ser futura.\n";
        }

        if (!errores.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setTitle("Faltan datos");
            alert.setContentText(errores);
            alert.showAndWait();
            return;
        }

        MascotaDAO.insertar(nombre, especie, nacimiento, dueno, telefono);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setTitle("Mascota guardada");
        alert.setContentText(nombre + " se ha dado de alta correctamente.");
        alert.showAndWait();

        cerrar();
    }

    @FXML
    private void cancelar(ActionEvent event) {
        cerrar();
    }

    private void cerrar() {
        Stage stage = (Stage) txtNombre.getScene().getWindow();
        stage.close();
    }
}
