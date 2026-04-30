package modelo;

import java.sql.Timestamp;

public class Venta {
    private int idVenta;
    private Timestamp fecha;
    private int total;

    // -- CONSTRUCTORES

    public Venta() {
    }

    public Venta(int total) {
        this.setTotal(total);
    }

    //-- GETTERS--

    public int getIdVenta() {
        return idVenta;
    }

    public Timestamp getFecha() {
        return fecha;
    }

    public int getTotal() {
        return total;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    //-- SETTERS --
    public void setTotal(int total) {
        this.total = total;
    }

    public void setFecha(Timestamp fecha) {
        this.fecha = fecha;
    }
}
