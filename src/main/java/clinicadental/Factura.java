package clinicadental;

public class Factura {
    private final String id;
    private final int medicoId;
    private final String citaId;
    private final double total;
    private final String fecha; 
    private final String metodoPago;

    public Factura(String id, int medicoId, String citaId, double total, String fecha, String metodoPago) {
        this.id = id;
        this.medicoId = medicoId;
        this.citaId = citaId;
        this.total = total;
        this.fecha = fecha;
        this.metodoPago = metodoPago;
    }

    public String getId() { return id; }
    public int getMedicoId() { return medicoId; }
    public String getCitaId() { return citaId; }
    public double getTotal() { return total; }
    public String getFecha() { return fecha; }
    public String getMetodoPago() { return metodoPago; }
}
