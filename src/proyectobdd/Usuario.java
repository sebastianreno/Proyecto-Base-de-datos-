package proyectobdd;

public class Usuario {

    private int id;
    private String codigo;
    private String nombre;
    private String correo;
    private String estado;

    public Usuario(int id, String codigo, String nombre, String correo, String estado) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.correo = correo;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + estado + ")";
    }
}
