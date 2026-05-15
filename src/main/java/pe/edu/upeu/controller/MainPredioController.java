package pe.edu.upeu.controller;

import jakarta.inject.Inject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import pe.edu.upeu.enums.EstadoPago;
import pe.edu.upeu.model.Predio;
import pe.edu.upeu.service.PredioSeriveImp;
import pe.edu.upeu.service.PredioService;


public class MainPredioController {
    @Inject
    PredioService cs;

    // TextFields
    @FXML
    private TextField txtClave, txtPropietario, txtDireccion, txtMonto, txtAnios;

    @FXML
    private TextField txtFiltroMonto, txtFiltroAnios;

    // ComboBox
    @FXML
    private ComboBox<String> cbEstado;

    // Tabla
    @FXML
    private TableView<Predio> tablaPredios;

    @FXML
    private TableColumn<Predio, String> colClave, colPropietario, colDireccion;

    @FXML
    private TableColumn<Predio, Double> colMonto;

    @FXML
    private TableColumn<Predio, Integer> colAnios;

    @FXML
    private TableColumn<Predio, EstadoPago> colEstado;

    // Service
    private PredioService service = new PredioSeriveImp();

    private ObservableList<Predio> listaObservable;

    // Inicializar
    @FXML
    public void initialize() {

        cbEstado.getItems().addAll("PAGADO", "PENDIENTE");

        // Configurar columnas
        colClave.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getClaveCatastral()));
        colPropietario.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getPropietario()));
        colDireccion.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDireccion()));
        colMonto.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getMontoAdeudado()));
        colAnios.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getAniosDeuda()));
        colEstado.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getEstadoPago()));

        listar();
    }

    // LISTAR
    public void listar() {
        listaObservable = FXCollections.observableArrayList(service.listar());
        tablaPredios.setItems(listaObservable);
    }

    // GUARDAR
    @FXML
    public void guardar() {
        Predio p = new Predio(
                txtClave.getText(),
                txtPropietario.getText(),
                txtDireccion.getText(),
                Double.parseDouble(txtMonto.getText()),
                Integer.parseInt(txtAnios.getText()),
                EstadoPago.valueOf(cbEstado.getValue())
        );

        service.guardar(p);
        listar();
        limpiar();
    }

    // ELIMINAR
    @FXML
    public void eliminar() {
        int index = tablaPredios.getSelectionModel().getSelectedIndex();
        if (index >= 0) {
            service.eliminar(index);
            listar();
        }
    }


    @FXML
    public void seleccionar() {
        Predio p = tablaPredios.getSelectionModel().getSelectedItem();
        if (p != null) {
            txtClave.setText(p.getClaveCatastral());
            txtPropietario.setText(p.getPropietario());
            txtDireccion.setText(p.getDireccion());
            txtMonto.setText(String.valueOf(p.getMontoAdeudado()));
            txtAnios.setText(String.valueOf(p.getAniosDeuda()));
            cbEstado.setValue(p.getEstadoPago().toString());
        }
    }

    // ACTUALIZAR
    @FXML
    public void actualizar() {
        int index = tablaPredios.getSelectionModel().getSelectedIndex();

        if (index >= 0) {
            Predio p = new Predio(
                    txtClave.getText(),
                    txtPropietario.getText(),
                    txtDireccion.getText(),
                    Double.parseDouble(txtMonto.getText()),
                    Integer.parseInt(txtAnios.getText()),
                    EstadoPago.valueOf(cbEstado.getValue())
            );

            service.actualizar(index, p);
            listar();
            limpiar();
        }
    }

    // LIMPIAR CAMPOS
    public void limpiar() {
        txtClave.clear();
        txtPropietario.clear();
        txtDireccion.clear();
        txtMonto.clear();
        txtAnios.clear();


    }
    // FILTRAR POR MONTO
    @FXML
    public void filtrarMonto() {
        double monto = Double.parseDouble(txtFiltroMonto.getText());
        tablaPredios.setItems(
                FXCollections.observableArrayList(service.filtrarPorMonto(monto))
        );
    }

    // FILTRAR POR AÑOS
    @FXML
    public void filtrarAnios() {
        int anios = Integer.parseInt(txtFiltroAnios.getText());
        tablaPredios.setItems(
                FXCollections.observableArrayList(service.filtrarPorAnios(anios))
        );
    }

    // MARCAR COMO PAGADO
    @FXML
    public void marcarPagado() {
        int index = tablaPredios.getSelectionModel().getSelectedIndex();
        if (index >= 0) {
            service.actualizarEstadoPago(index, "PAGADO");
            listar();
        }
    }
}