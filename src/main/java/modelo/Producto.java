package modelo;

public class Producto {
    private int idProducto;
    private String nombre;
    private String codigoBarras;
    private int precioVenta;

//constructores del objeto producto

    public Producto() {
    }

    public Producto( String nombre, String codigoBarras, int precioVenta) {
        this.setNombre(nombre);
        this.setCodigoBarras(codigoBarras);
        this.setPrecioVenta(precioVenta);
    }


    //---GETTERS---

    public int getIdProducto() {
        return idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public int getPrecioVenta() {
        return precioVenta;
    }


    //---SETTERS---

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public void setNombre(String nombre) {
        if (nombre == null) {
            throw new IllegalArgumentException("[¡ERROR!] El producto debe tener un nombre.");
        }
        this.nombre = nombre;
    }

    public void setCodigoBarras(String codigoBarras) {
        if (codigoBarras == null) {
            throw new IllegalArgumentException("[¡ERROR!] Debe registrar el codigo de barras del prodcuto.");
        }
        this.codigoBarras = codigoBarras;
    }

    public void setPrecioVenta(int precioVenta) {
        if (precioVenta <= 0) {
            throw new IllegalArgumentException("[¡ERROR!] El precio de venta del producto no puede ser negativo ni cero.");
        }
        this.precioVenta = precioVenta;
    }

}
