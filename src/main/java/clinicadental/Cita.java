package clinicadental;

public class Cita {
    private String id;
    private Paciente paciente;
    private String especialidad;
    private Medico medico;
    private String tipo;
    private String fecha; 
    private String hora; 
    private boolean realizada;
    private String metodoPago;
    private Factura factura;

    public Cita(String id, Paciente paciente, String especialidad, Medico medico, String tipo, String fecha, String hora, boolean realizada, String metodoPago) {
        this.id = id;
        this.paciente = paciente;
        this.especialidad = especialidad;
        this.medico = medico;
        this.tipo = tipo;
        this.fecha = fecha;
        this.hora = hora;
        this.realizada = realizada;
        this.metodoPago = metodoPago;
    }

    public String getId() { return id; }
    public Paciente getPaciente() { return paciente; }
    public String getEspecialidad() { return especialidad; }
    public Medico getMedico() { return medico; }
    public String getTipo() { return tipo; }
    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    public boolean isRealizada() { return realizada; }
    public String getMetodoPago() { return metodoPago; }
    public Factura getFactura() { return factura; }

    public void setRealizada(boolean realizada) { this.realizada = realizada; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
    public void setFactura(Factura factura) { this.factura = factura; }

    void setFecha(String fecha) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    void setHora(String hourStringNormalize) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    void setMedico(Medico m) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    void setEspecialidad(String especialidad) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
