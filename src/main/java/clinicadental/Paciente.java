package clinicadental;

public class Paciente {
    private final String id;
    private String nombre;
    private int edad;
    private String eps;
    private String telefono;

    public Paciente(String id, String nombre, int edad, String eps, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.eps = eps;
        this.telefono = telefono;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getEps() { return eps; }
    public String getTelefono() { return telefono; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setEps(String eps) { this.eps = eps; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public String toString() {
        return nombre + " (" + id + ")";
    }
}
