package modelo;

public class DetalleVenta {
    private int idDetalle;
    private int idVenta;
    private int idProducto;
    private int cantidad;
    private int precioUnitario;

    public DetalleVenta() {
    }

    public DetalleVenta(int idDetalle, int idVenta, int idProducto, int cantidad, int precioUnitario) {
        this.setIdDetalle(idDetalle);
        this.setIdVenta(idVenta);
        this.setIdProducto(idProducto);
        this.setCantidad(cantidad);
        this.setPrecioUnitario(precioUnitario);
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getPrecioUnitario() {
        return precioUnitario;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("[¡ERROR!] la cantidad debe ser mayor a cero");
        }
        this.cantidad = cantidad;
    }

    public void setPrecioUnitario(int precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getSubtotal() {
        return this.cantidad * this.precioUnitario;
    }
}
