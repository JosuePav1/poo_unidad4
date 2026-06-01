package modelo;

import java.util.ArrayList;
import java.util.List;

public class Pelicula extends ContenidoAudiovisual {
    private String estudio;
    private List<Actor> actores;

    public Pelicula(String titulo, int duracion, String genero, String estudio) {
        super(titulo, duracion, genero);
        this.estudio = estudio;
        this.actores = new ArrayList<>();
    }

    public String getEstudio() { return estudio; }
    public List<Actor> getActores() { return actores; }

    public void agregarActor(Actor actor) {
        actores.add(actor);
    }

    @Override
    public String mostrarDetalles() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== PELICULA ===\n");
        sb.append("Titulo: ").append(getTitulo()).append("\n");
        sb.append("Duracion: ").append(getDuracionEnMinutos()).append(" min\n");
        sb.append("Genero: ").append(getGenero()).append("\n");
        sb.append("Estudio: ").append(estudio).append("\n");
        sb.append("Actores:\n");
        for (Actor a : actores) {
            sb.append("  - ").append(a).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String toCSV() {
        StringBuilder sb = new StringBuilder();
        sb.append("PELICULA,").append(getTitulo()).append(",")
          .append(getDuracionEnMinutos()).append(",")
          .append(getGenero()).append(",").append(estudio);
        for (Actor a : actores) {
            sb.append(",").append(a.getId());
        }
        return sb.toString();
    }
}