package cesur.dam.huellas.controllers;

import cesur.dam.huellas.dao.MascotaDAO;
import cesur.dam.huellas.models.Mascota;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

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
}
