package clinicadental;

public class Usuario {
    private final String username;
    private final String password;
    private final Rol rol;
    private final String nombre;

    public Usuario(String username, String password, Rol rol, String nombre) {
        this.username = username;
        this.password = password;
        this.rol = rol;
        this.nombre = nombre;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public Rol getRol() { return rol; }
    public String getNombre() { return nombre; }
}
