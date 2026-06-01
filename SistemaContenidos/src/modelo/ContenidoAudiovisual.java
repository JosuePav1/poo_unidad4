package modelo;

public abstract class ContenidoAudiovisual {
    private static int contador = 0;
    private final int id;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;

    public ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
        this.id = ++contador;
        this.titulo = titulo;
        this.duracionEnMinutos = duracionEnMinutos;
        this.genero = genero;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public int getDuracionEnMinutos() { return duracionEnMinutos; }
    public String getGenero() { return genero; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setDuracionEnMinutos(int d) { this.duracionEnMinutos = d; }
    public void setGenero(String genero) { this.genero = genero; }

    public abstract String mostrarDetalles();
    public abstract String toCSV();
}