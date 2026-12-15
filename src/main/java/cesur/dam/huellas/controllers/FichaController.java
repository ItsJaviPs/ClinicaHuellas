package cesur.dam.huellas.controllers;

import cesur.dam.huellas.models.Mascota;
import cesur.dam.huellas.models.Visita;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.net.URL;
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
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;

        lblTitulo.setText("Ficha de " + mascota.getNombre());
        lblEspecie.setText(mascota.getEspecie());
        lblNacimiento.setText(mascota.getFechaNacimiento() == null ? "Sin indicar" : mascota.getFechaNacimiento().toString());
        lblDueno.setText(mascota.getNombreDueno());
        lblTelefono.setText(mascota.getTelefonoDueno().isEmpty() ? "Sin indicar" : mascota.getTelefonoDueno());
        lblUltimaVisita.setText(mascota.getUltimaVisita() == null ? "Ninguna" : mascota.getUltimaVisita().toString());

        tablaVisitas.setItems(mascota.getVisitas());
        lblTotal.setText(String.format("Total facturado: %.2f €", mascota.getTotalFacturado()));
    }

    @FXML
    private void cerrar(ActionEvent event) {
        Stage stage = (Stage) lblTitulo.getScene().getWindow();
        stage.close();
    }
}
