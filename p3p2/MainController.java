import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class MainController {
    // IDs de Scene Builder (Cámbialos si cambias el FXML)
    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, String> colNombre, colCategoria;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, Integer> colCantidad;
    @FXML private ProgressBar progressBar;
    @FXML private Label labelEstado;

    private ObservableList<Producto> listaProductos = FXCollections.observableArrayList();
    private final String ARCHIVO_DATOS = "inventario.txt";

    @FXML
    public void initialize() {
        // Configuración de columnas
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        tablaProductos.setItems(listaProductos);
        
        onCargarConHilos(); // Carga automática al iniciar
    }

    @FXML
    private void onNuevoProducto() throws IOException {
        // Asegúrate de que el nombre del FXML del formulario sea correcto
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Formulariovista.fxml")); 
        Parent root = loader.load();
        
        FormulariovistaController formCtrl = loader.getController();
        formCtrl.setListaCompartida(listaProductos);

        Stage stage = new Stage();
        stage.setTitle("Añadir Nuevo Registro");
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    private void onCargarConHilos() {
        Thread hiloCarga = new Thread(() -> {
            try {
                File file = new File(ARCHIVO_DATOS);
                if (!file.exists()) {
                    Platform.runLater(() -> labelEstado.setText("Archivo no encontrado."));
                    return;
                }

                List<String> lineas = Files.readAllLines(Paths.get(ARCHIVO_DATOS));
                Platform.runLater(() -> {
                    listaProductos.clear();
                    progressBar.setProgress(0);
                });

                for (int i = 0; i < lineas.size(); i++) {
                    Thread.sleep(150); // Simulación de proceso pesado
                    String[] datos = lineas.get(i).split(",");
                    Producto p = new Producto(datos[0], datos[1], Double.parseDouble(datos[2]), Integer.parseInt(datos[3]));
                    
                    final double progreso = (double) (i + 1) / lineas.size();
                    Platform.runLater(() -> {
                        listaProductos.add(p);
                        labelEstado.setText("Leyendo: " + p.getNombre());
                        progressBar.setProgress(progreso);
                    });
                }
                Platform.runLater(() -> labelEstado.setText("Datos cargados con éxito."));
            } catch (Exception e) {
                Platform.runLater(() -> labelEstado.setText("Error en la lectura de datos."));
            }
        });
        hiloCarga.setDaemon(true); // Se cierra si la App se cierra
        hiloCarga.start();
    }

    @FXML
    private void onGuardar() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_DATOS))) {
            for (Producto p : listaProductos) {
                pw.println(p.toString());
            }
            labelEstado.setText("Archivo guardado en disco.");
        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo guardar el archivo.", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void onEliminar() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            listaProductos.remove(seleccionado);
            labelEstado.setText("Elemento eliminado.");
        }
    }

    private void mostrarAlerta(String titulo, String msg, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}

/*import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class ClienteController {
    @FXML private TableView<Cliente> tablaClientes;
    @FXML private TableColumn<Cliente, String> colId, colNombre, colEmail;
    @FXML private TableColumn<Cliente, Integer> colPuntos;
    @FXML private ProgressBar progressBar;
    @FXML private Label labelEstado;

    private ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();
    private final String ARCHIVO = "clientes.txt";

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPuntos.setCellValueFactory(new PropertyValueFactory<>("puntos"));
        tablaClientes.setItems(listaClientes);
        
        onCargar(); 
    }

    @FXML
    private void onCargar() {
        Thread hilo = new Thread(() -> {
            try {
                File file = new File(ARCHIVO);
                if (!file.exists()) return;

                List<String> lineas = Files.readAllLines(Paths.get(ARCHIVO));
                Platform.runLater(() -> {
                    listaClientes.clear();
                    progressBar.setProgress(0);
                });

                for (int i = 0; i < lineas.size(); i++) {
                    Thread.sleep(150); // Simulación de carga pesada
                    String[] d = lineas.get(i).split(",");
                    Cliente c = new Cliente(d[0], d[1], d[2], Integer.parseInt(d[3]));
                    
                    final double progreso = (double) (i + 1) / lineas.size();
                    Platform.runLater(() -> {
                        listaClientes.add(c);
                        labelEstado.setText("Cargando cliente: " + c.getNombre());
                        progressBar.setProgress(progreso);
                    });
                }
                Platform.runLater(() -> labelEstado.setText("Clientes cargados."));
            } catch (Exception e) {
                Platform.runLater(() -> labelEstado.setText("Error de archivo."));
            }
        });
        hilo.setDaemon(true); // Hilo demonio para que no bloquee el cierre
        hilo.start();
    }

    @FXML
    private void onGuardar() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
            for (Cliente c : listaClientes) pw.println(c.toString());
            labelEstado.setText("Guardado exitoso.");
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Error al guardar").show();
        }
    }

    @FXML
    private void onNuevo() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/FormularioCliente.fxml"));
        Parent root = loader.load();
        
        // Pasamos la lista para que el formulario la actualice
        FormularioClienteController ctrl = loader.getController();
        ctrl.setListaCompartida(listaClientes);

        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.setTitle("Registrar Cliente");
        stage.show();
    }
} */

    /*import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class VehiculoController {
    @FXML private TableView<Vehiculo> tablaVehiculos;
    @FXML private TableColumn<Vehiculo, String> colPlaca, colMarca;
    @FXML private TableColumn<Vehiculo, Double> colModelo, colPrecio;
    @FXML private ProgressBar progressBar;
    @FXML private Label labelEstado;

    private ObservableList<Vehiculo> listaVehiculos = FXCollections.observableArrayList();
    private final String ARCHIVO = "vehiculos.txt";

    @FXML
    public void initialize() {
        // Configuración de columnas
        colPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        tablaVehiculos.setItems(listaVehiculos);
        
        onCargar(); // Carga inicial con hilos
    }

    @FXML
    private void onCargar() {
        Thread hiloCarga = new Thread(() -> {
            try {
                File file = new File(ARCHIVO);
                if (!file.exists()) {
                    Platform.runLater(() -> labelEstado.setText("Sin datos previos."));
                    return;
                }

                List<String> lineas = Files.readAllLines(Paths.get(ARCHIVO));
                Platform.runLater(() -> {
                    listaVehiculos.clear();
                    progressBar.setProgress(0);
                });

                for (int i = 0; i < lineas.size(); i++) {
                    Thread.sleep(200); // Simulación de carga pesada
                    String[] datos = lineas.get(i).split(",");
                    Vehiculo v = new Vehiculo(datos[0], datos[1], Double.parseDouble(datos[2]), Double.parseDouble(datos[3]));
                    
                    final double progreso = (double) (i + 1) / lineas.size();
                    Platform.runLater(() -> {
                        listaVehiculos.add(v);
                        labelEstado.setText("Cargando: " + v.getPlaca());
                        progressBar.setProgress(progreso);
                    });
                }
                Platform.runLater(() -> labelEstado.setText("Inventario de vehículos listo."));
            } catch (Exception e) {
                Platform.runLater(() -> labelEstado.setText("Error al leer el archivo."));
            }
        });
        hiloCarga.setDaemon(true); // Evita que el hilo bloquee el cierre de la App
        hiloCarga.start();
    }

    @FXML
    private void onGuardar() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
            for (Vehiculo v : listaVehiculos) {
                pw.println(v.toString());
            }
            labelEstado.setText("Vehículos guardados correctamente.");
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "Error al escribir en disco.").show();
        }
    }

    @FXML
    private void onNuevoVehiculo() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/FormularioVehiculo.fxml"));
        Parent root = loader.load();
        
        FormularioVehiculoController formCtrl = loader.getController();
        formCtrl.setListaCompartida(listaVehiculos);

        Stage stage = new Stage();
        stage.setTitle("Registro de Vehículo");
        stage.setScene(new Scene(root));
        stage.show();
    }
} */


    //tienda

    /*import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class TiendaController {
    // Componentes de la Tabla
    @FXML private TableView<Articulo> tablaTienda;
    @FXML private TableColumn<Articulo, String> colId, colNombre;
    @FXML private TableColumn<Articulo, Double> colPrecio;
    @FXML private TableColumn<Articulo, Integer> colCantidad, colStock;

    // Componentes del Formulario (en la misma ventana)
    @FXML private TextField txtId, txtNombre, txtPrecio, txtCantidad, txtStock;
    
    // Feedback Visual
    @FXML private ProgressBar progressBar;
    @FXML private Label labelEstado;

    private ObservableList<Articulo> listaArticulos = FXCollections.observableArrayList();
    private final String ARCHIVO = "tienda_inventario.txt";

    @FXML
    public void initialize() {
        // Configurar Columnas
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colCantidad.setCellValueFactory(new PropertyValueFactory<>("cantidad"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        
        tablaTienda.setItems(listaArticulos);
        
        // Carga inicial asíncrona (Hilo Demonio)
        onCargar();
    }

    @FXML
    private void onAgregar() {
        try {
            // Validación básica
            if (txtId.getText().isEmpty() || txtNombre.getText().isEmpty()) {
                labelEstado.setText("Error: ID y Nombre obligatorios.");
                return;
            }

            Articulo nuevo = new Articulo(
                txtId.getText(),
                txtNombre.getText(),
                Double.parseDouble(txtPrecio.getText()),
                Integer.parseInt(txtCantidad.getText()),
                Integer.parseInt(txtStock.getText())
            );

            listaArticulos.add(nuevo);
            limpiarCampos();
            labelEstado.setText("Artículo agregado a la lista.");
        } catch (NumberFormatException e) {
            labelEstado.setText("Error: Verifique precios y cantidades.");
        }
    }

    @FXML
    private void onGuardarArchivo() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO))) {
            for (Articulo a : listaArticulos) {
                pw.println(a.toString());
            }
            labelEstado.setText("Archivo guardado exitosamente.");
        } catch (IOException e) {
            labelEstado.setText("Error al escribir el archivo.");
        }
    }

    @FXML
    private void onCargar() {
        Thread hilo = new Thread(() -> {
            try {
                File f = new File(ARCHIVO);
                if (!f.exists()) return;

                List<String> lineas = Files.readAllLines(Paths.get(ARCHIVO));
                Platform.runLater(() -> listaArticulos.clear());

                for (int i = 0; i < lineas.size(); i++) {
                    Thread.sleep(100); // Efecto visual de carga
                    String[] d = lineas.get(i).split(",");
                    Articulo a = new Articulo(d[0], d[1], Double.parseDouble(d[2]), 
                                              Integer.parseInt(d[3]), Integer.parseInt(d[4]));
                    
                    double progreso = (double) (i + 1) / lineas.size();
                    Platform.runLater(() -> {
                        listaArticulos.add(a);
                        progressBar.setProgress(progreso);
                    });
                }
                Platform.runLater(() -> labelEstado.setText("Inventario cargado."));
            } catch (Exception e) {
                Platform.runLater(() -> labelEstado.setText("Error en la carga."));
            }
        });
        hilo.setDaemon(true);
        hilo.start();
    }

    @FXML
    private void onEliminar() {
        Articulo seleccionado = tablaTienda.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            listaArticulos.remove(seleccionado);
            labelEstado.setText("Eliminado: " + seleccionado.getNombre());
        }
    }

    private void limpiarCampos() {
        txtId.clear();
        txtNombre.clear();
        txtPrecio.clear();
        txtCantidad.clear();
        txtStock.clear();
        txtId.requestFocus();
    }
} */