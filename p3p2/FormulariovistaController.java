import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class FormulariovistaController {
    @FXML private TextField txtNombre, txtCategoria, txtPrecio, txtCantidad;
    private ObservableList<Producto> listaCompartida;

    public void setListaCompartida(ObservableList<Producto> lista) {
        this.listaCompartida = lista;
    }

    @FXML
    private void guardar() {
        if (camposVacios()) {
            new Alert(Alert.AlertType.WARNING, "Faltan datos por rellenar").show();
            return;
        }

        try {
            Producto p = new Producto(
                txtNombre.getText(), 
                txtCategoria.getText(), 
                Double.parseDouble(txtPrecio.getText()), 
                Integer.parseInt(txtCantidad.getText())
            );
            listaCompartida.add(p);
            cerrar();
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Error: Precio (decimal) y Cantidad (entero)").show();
        }
    }

    private boolean camposVacios() {
        return txtNombre.getText().isEmpty() || txtPrecio.getText().isEmpty();
    }

    @FXML
    private void cerrar() {
        Stage stage = (Stage) txtNombre.getScene().getWindow();
        stage.close();
    }
}
/*import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class FormularioClienteController {
    @FXML private TextField txtId, txtNombre, txtEmail, txtPuntos;
    private ObservableList<Cliente> listaCompartida;

    public void setListaCompartida(ObservableList<Cliente> lista) {
        this.listaCompartida = lista;
    }

    @FXML
    private void guardar() {
        try {
            Cliente c = new Cliente(
                txtId.getText(),
                txtNombre.getText(),
                txtEmail.getText(),
                Integer.parseInt(txtPuntos.getText())
            );
            listaCompartida.add(c);
            cerrar();
        } catch (Exception e) {
            // Manejo de error simple
        }
    }

    @FXML
    private void cerrar() {
        Stage stage = (Stage) txtId.getScene().getWindow();
        stage.close();
    }
} */

    /*import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class FormularioVehiculoController {
    @FXML private TextField txtPlaca, txtMarca, txtModelo, txtPrecio;
    private ObservableList<Vehiculo> listaCompartida;

    public void setListaCompartida(ObservableList<Vehiculo> lista) {
        this.listaCompartida = lista;
    }

    @FXML
    private void guardar() {
        if (txtPlaca.getText().isEmpty() || txtMarca.getText().isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Complete los campos obligatorios").show();
            return;
        }

        try {
            Vehiculo v = new Vehiculo(
                txtPlaca.getText(),
                txtMarca.getText(),
                Double.parseDouble(txtModelo.getText()),
                Double.parseDouble(txtPrecio.getText())
            );
            listaCompartida.add(v);
            cerrar();
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Modelo y Precio deben ser números").show();
        }
    }

    @FXML
    private void cerrar() {
        Stage stage = (Stage) txtPlaca.getScene().getWindow();
        stage.close();
    }
} */

    /*TableColumns: colPlaca, colMarca, colModelo, colPrecio.

TextFields: txtPlaca, txtMarca, txtModelo, txtPrecio.

 OnAction: #onCargar, #onGuardar, #onNuevoVehiculo y #guardar. */