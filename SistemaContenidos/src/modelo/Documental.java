package modelo;

import java.util.ArrayList;
import java.util.List;

public class Documental extends ContenidoAudiovisual {
    private String tema;
    private List<Investigador> investigadores;

    public Documental(String titulo, int duracion, String genero, String tema) {
        super(titulo, duracion, genero);
        this.tema = tema;
        this.investigadores = new ArrayList<>();
    }

    public String getTema() { return tema; }
    public List<Investigador> getInvestigadores() { return investigadores; }

    public void agregarInvestigador(Investigador inv) {
        investigadores.add(inv);
    }

    @Override
    public String mostrarDetalles() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== DOCUMENTAL ===\n");
        sb.append("Titulo: ").append(getTitulo()).append("\n");
        sb.append("Tema: ").append(tema).append("\n");
        sb.append("Investigadores:\n");
        for (Investigador inv : investigadores) {
            sb.append("  - ").append(inv).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String toCSV() {
        StringBuilder sb = new StringBuilder();
        sb.append("DOCUMENTAL,").append(getTitulo()).append(",")
          .append(getDuracionEnMinutos()).append(",")
          .append(getGenero()).append(",").append(tema);
        for (Investigador inv : investigadores) {
            sb.append(",").append(inv.getId());
        }
        return sb.toString();
    }
}