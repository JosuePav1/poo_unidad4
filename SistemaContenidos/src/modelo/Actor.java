package modelo;

public class Actor {
    private static int contador = 0;
    private final int id;
    private String nombre;
    private String apellido;
    private String nacionalidad;

    public Actor(String nombre, String apellido, String nacionalidad) {
        this.id = ++contador;
        this.nombre = nombre;
        this.apellido = apellido;
        this.nacionalidad = nacionalidad;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getNacionalidad() { return nacionalidad; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    @Override
    public String toString() {
        return getNombreCompleto() + " (" + nacionalidad + ")";
    }

    public String toCSV() {
        return id + "," + nombre + "," + apellido + "," + nacionalidad;
    }

    public static Actor fromCSV(String linea) {
        String[] partes = linea.split(",");
        return new Actor(partes[1], partes[2], partes[3]);
    }
}