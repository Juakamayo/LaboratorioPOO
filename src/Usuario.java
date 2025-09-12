import java.util.Objects;

public class Usuario {
    private String username;
    private String password;
    private String nombre;

    public Usuario(String username, String password, String nombre) {
        this.username = username;
        this.password = password;
        this.nombre = nombre;
    }

    public boolean validarCredenciales(String u, String p) {
        return Objects.equals(this.username, u) && Objects.equals(this.password, p);
    }

    public String getNombre() {
        return nombre;
    }
}