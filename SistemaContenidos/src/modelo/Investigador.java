package modelo;

public class Investigador {
    private static int contador = 0;
    private final int id;
    private String nombre;
    private String apellido;
    private String especialidad;

    public Investigador(String nombre, String apellido, String especialidad) {
        this.id = ++contador;
        this.nombre = nombre;
        this.apellido = apellido;
        this.especialidad = especialidad;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getEspecialidad() { return especialidad; }

    @Override
    public String toString() {
        return nombre + " " + apellido + " - " + especialidad;
    }

    public String toCSV() {
        return id + "," + nombre + "," + apellido + "," + especialidad;
    }

    public static Investigador fromCSV(String linea) {
        String[] partes = linea.split(",");
        return new Investigador(partes[1], partes[2], partes[3]);
    }
}