package modelo;

public class Temporada {
    private int numero;
    private int cantidadEpisodios;
    private String tituloTemporada;

    public Temporada(int numero, int cantidadEpisodios, String tituloTemporada) {
        this.numero = numero;
        this.cantidadEpisodios = cantidadEpisodios;
        this.tituloTemporada = tituloTemporada;
    }

    public int getNumero() { return numero; }
    public int getCantidadEpisodios() { return cantidadEpisodios; }
    public String getTituloTemporada() { return tituloTemporada; }

    @Override
    public String toString() {
        return "Temporada " + numero + ": " + tituloTemporada + " (" + cantidadEpisodios + " ep)";
    }

    public String toCSV() {
        return numero + "," + cantidadEpisodios + "," + tituloTemporada;
    }
}