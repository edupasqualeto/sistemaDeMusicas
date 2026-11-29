package model;

public class musicasModel {

    private String isrc;
    private String titulo;
    private int duracao;
    private String idioma;
    private boolean explicito;

    // isrc informado pelo usuario
    public musicasModel(String isrc, String titulo, int duracao, String idioma, boolean explicito) {
        this.isrc = isrc;
        this.titulo = titulo;
        this.duracao = duracao;
        this.idioma = idioma;
        this.explicito = explicito;
    }

    public String getIsrc() {
        return isrc;
    }

    public void setIsrc(String isrc) {
        this.isrc = isrc;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public boolean isExplicito() {
        return explicito;
    }

    public void setExplicito(boolean explicito) {
        this.explicito = explicito;
    }
}