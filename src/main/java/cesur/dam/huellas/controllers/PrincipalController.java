package cesur.dam.huellas.controllers;

import cesur.dam.huellas.App;
import cesur.dam.huellas.dao.MascotaDAO;
import cesur.dam.huellas.models.Mascota;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class PrincipalController implements Initializable {

    @FXML
    private TextField txtBuscar;
    @FXML
    private ChoiceBox<String> choiceEspecie;
    @FXML
    private TableView<Mascota> tablaMascotas;
    @FXML
    private TableColumn<Mascota, String> colNombre;
    @FXML
    private TableColumn<Mascota, String> colEspecie;
    @FXML
    private TableColumn<Mascota, String> colDueno;
    @FXML
    private Label lblResumen;
    @FXML
    private Label lblTotal;

    private ObservableList<Mascota> visibles;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        visibles = FXCollections.observableArrayList();
        tablaMascotas.setItems(visibles);

        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));
        colDueno.setCellValueFactory(new PropertyValueFactory<>("nombreDueno"));

        choiceEspecie.setItems(FXCollections.observableArrayList("Todas"));
        choiceEspecie.getItems().addAll(MascotaDAO.ESPECIES);
        choiceEspecie.setValue("Todas");

        txtBuscar.textProperty().addListener((obs, viejo, nuevo) -> filtrar());
        choiceEspecie.getSelectionModel().selectedItemProperty().addListener((obs, viejo, nuevo) -> filtrar());

        filtrar();
        actualizarResumen();
    }

    private void filtrar() {
        visibles.clear();
        String texto = txtBuscar.getText().trim().toLowerCase();
        String especie = choiceEspecie.getValue();

        for (Mascota m : MascotaDAO.getMascotas()) {
            boolean coincideNombre = m.getNombre().toLowerCase().contains(texto);
            boolean coincideEspecie = especie == null || especie.equals("Todas") || m.getEspecie().equals(especie);
            if (coincideNombre && coincideEspecie) {
                visibles.add(m);
            }
        }
    }

    private void actualizarResumen() {
        String resumen = "";
        for (String especie : MascotaDAO.ESPECIES) {
            resumen += especie + ": " + MascotaDAO.contarEspecie(especie) + "    ";
        }
        lblResumen.setText(resumen.trim());
        lblTotal.setText(String.format("Total facturado: %.2f €", MascotaDAO.totalFacturado()));
    }

    @FXML
    private void nuevaMascota(ActionEvent event) throws IOException {
        Parent root = App.loadFXML("alta");
        App.abrirModal(root, "Alta de mascota");
        filtrar();
        actualizarResumen();
    }

    @FXML
    private void verFicha(ActionEvent event) throws IOException {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAviso("Selecciona una mascota de la tabla para ver su ficha.");
            return;
        }

        FXMLLoader fxmlLoader = App.readFXML("ficha");
        Parent root = fxmlLoader.load();
        FichaController ficha = fxmlLoader.getController();
        ficha.setMascota(seleccionada);
        App.abrirModal(root, "Ficha de " + seleccionada.getNombre());

        actualizarResumen();
    }

    @FXML
    private void borrarMascota(ActionEvent event) {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAviso("Selecciona una mascota de la tabla para borrarla.");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText(null);
        alert.setTitle("Borrando...");
        alert.setContentText("¿Seguro que quieres borrar a " + seleccionada.getNombre() + "? Se perderán también sus visitas.");

        ButtonType okButton = new ButtonType("Sí", ButtonBar.ButtonData.YES);
        ButtonType noButton = new ButtonType("No", ButtonBar.ButtonData.NO);
        alert.getButtonTypes().setAll(okButton, noButton);
        var result = alert.showAndWait();

        if (result.get() == okButton) {
            MascotaDAO.borrar(seleccionada);
            filtrar();
            actualizarResumen();
        }
    }

    private void mostrarAviso(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setTitle("Aviso");
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
