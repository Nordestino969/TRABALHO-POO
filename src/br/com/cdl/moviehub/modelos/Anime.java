package br.com.cdl.moviehub.modelos;

public class Anime extends Titulo{
        private String studio;
        private String categoria;

    public String getStudio() {
        return studio;
    }

    public void setStudio(String studio) {
        this.studio = studio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public int getDuracaoEmMinutos() {
        return getTotalEmMinutos();
    }
}
