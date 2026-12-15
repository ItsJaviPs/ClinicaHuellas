package cesur.dam.huellas.controllers;

import cesur.dam.huellas.dao.MascotaDAO;
import cesur.dam.huellas.models.Mascota;
import cesur.dam.huellas.models.Visita;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class FichaController implements Initializable {

    @FXML
    private Label lblTitulo;
    @FXML
    private Label lblEspecie;
    @FXML
    private Label lblNacimiento;
    @FXML
    private Label lblDueno;
    @FXML
    private Label lblTelefono;
    @FXML
    private Label lblUltimaVisita;
    @FXML
    private TableView<Visita> tablaVisitas;
    @FXML
    private TableColumn<Visita, String> colFecha;
    @FXML
    private TableColumn<Visita, String> colMotivo;
    @FXML
    private TableColumn<Visita, String> colImporte;
    @FXML
    private DatePicker dateFecha;
    @FXML
    private TextField txtMotivo;
    @FXML
    private TextField txtImporte;
    @FXML
    private Label lblNumVisitas;
    @FXML
    private Label lblTotal;

    private Mascota mascota;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colFecha.setCellValueFactory((var cellData) -> {
            Visita v = cellData.getValue();
            return new SimpleStringProperty(v.getFecha().toString());
        });
        colMotivo.setCellValueFactory((var cellData) -> {
            Visita v = cellData.getValue();
            return new SimpleStringProperty(v.getMotivo());
        });
        colImporte.setCellValueFactory((var cellData) -> {
            Visita v = cellData.getValue();
            return new SimpleStringProperty(String.format("%.2f €", v.getImporte()));
        });

        dateFecha.setValue(LocalDate.now());

        txtImporte.textProperty().addListener((obs, viejo, nuevo) -> {
            if (!nuevo.matches("\\d*([.,]\\d{0,2})?")) {
                txtImporte.setText(viejo);
            }
        });
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;

        lblTitulo.setText("Ficha de " + mascota.getNombre());
        lblEspecie.setText(mascota.getEspecie());
        lblNacimiento.setText(mascota.getFechaNacimiento() == null ? "Sin indicar" : mascota.getFechaNacimiento().toString());
        lblDueno.setText(mascota.getNombreDueno());
        lblTelefono.setText(mascota.getTelefonoDueno().isEmpty() ? "Sin indicar" : mascota.getTelefonoDueno());

        tablaVisitas.setItems(mascota.getVisitas());
        actualizarTotales();
    }

    private void actualizarTotales() {
        lblUltimaVisita.setText(mascota.getUltimaVisita() == null ? "Ninguna" : mascota.getUltimaVisita().toString());
        lblNumVisitas.setText("Nº de visitas: " + mascota.getVisitas().size());
        lblTotal.setText(String.format("Total facturado: %.2f €", mascota.getTotalFacturado()));
    }

    @FXML
    private void registrarVisita(ActionEvent event) {
        LocalDate fecha = dateFecha.getValue();
        String motivo = txtMotivo.getText().trim();
        String importeTexto = txtImporte.getText().trim().replace(",", ".");

        String errores = "";
        if (fecha == null) {
            errores += "- Elige la fecha de la visita.\n";
        } else if (fecha.isAfter(LocalDate.now())) {
            errores += "- La fecha no puede ser futura.\n";
        }
        if (motivo.isEmpty()) {
            errores += "- Escribe el motivo de la visita.\n";
        }
        if (importeTexto.isEmpty() || importeTexto.equals(".")) {
            errores += "- Escribe el importe.\n";
        }

        if (!errores.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setTitle("Faltan datos");
            alert.setContentText(errores);
            alert.showAndWait();
            return;
        }

        MascotaDAO.registrarVisita(mascota, fecha, motivo, Double.parseDouble(importeTexto));

        txtMotivo.clear();
        txtImporte.clear();
        dateFecha.setValue(LocalDate.now());
        actualizarTotales();
    }

    @FXML
    private void cerrar(ActionEvent event) {
        Stage stage = (Stage) lblTitulo.getScene().getWindow();
        stage.close();
    }
}
