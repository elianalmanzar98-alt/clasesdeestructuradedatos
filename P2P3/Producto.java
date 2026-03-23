import javafx.beans.property.*;

public class Producto {
    private final StringProperty nombre;
    private final StringProperty categoria;
    private final DoubleProperty precio;
    private final IntegerProperty cantidad;

    public Producto(String nombre, String categoria, double precio, int cantidad) {
        this.nombre = new SimpleStringProperty(nombre);
        this.categoria = new SimpleStringProperty(categoria);
        this.precio = new SimpleDoubleProperty(precio);
        this.cantidad = new SimpleIntegerProperty(cantidad);
    }

    public String getNombre() { return nombre.get(); }
    public String getCategoria() { return categoria.get(); }
    public double getPrecio() { return precio.get(); }
    public int getCantidad() { return cantidad.get(); }

    @Override
    public String toString() {
        return getNombre() + "," + getCategoria() + "," + getPrecio() + "," + getCantidad();
    }
}


/*import javafx.beans.property.*;

public class Cliente {
    private final StringProperty id;
    private final StringProperty nombre;
    private final StringProperty email;
    private final IntegerProperty puntos;

    public Cliente(String id, String nombre, String email, int puntos) {
        this.id = new SimpleStringProperty(id);
        this.nombre = new SimpleStringProperty(nombre);
        this.email = new SimpleStringProperty(email);
        this.puntos = new SimpleIntegerProperty(puntos);
    }

    // Getters para la TableView
    public String getId() { return id.get(); }
    public String getNombre() { return nombre.get(); }
    public String getEmail() { return email.get(); }
    public int getPuntos() { return puntos.get(); }

    @Override
    public String toString() {
        // Formato CSV para el archivo .txt
        return getId() + "," + getNombre() + "," + getEmail() + "," + getPuntos();
    }
}*/