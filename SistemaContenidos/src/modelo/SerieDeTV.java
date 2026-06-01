package modelo;

import java.util.ArrayList;
import java.util.List;

public class SerieDeTV extends ContenidoAudiovisual {
    private int numTemporadas;
    private List<Temporada> temporadas;

    public SerieDeTV(String titulo, int duracion, String genero, int numTemporadas) {
        super(titulo, duracion, genero);
        this.numTemporadas = numTemporadas;
        this.temporadas = new ArrayList<>();
    }

    public int getNumTemporadas() { return numTemporadas; }
    public List<Temporada> getTemporadas() { return temporadas; }

    public void agregarTemporada(Temporada t) {
        temporadas.add(t);
    }

    @Override
    public String mostrarDetalles() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== SERIE ===\n");
        sb.append("Titulo: ").append(getTitulo()).append("\n");
        sb.append("Genero: ").append(getGenero()).append("\n");
        sb.append("Temporadas: ").append(numTemporadas).append("\n");
        for (Temporada t : temporadas) {
            sb.append("  - ").append(t).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String toCSV() {
        return "SERIE," + getTitulo() + "," + getDuracionEnMinutos() + ","
               + getGenero() + "," + numTemporadas;
    }
}