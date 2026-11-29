package model;

public class plataformaDeStreamingModel {

    private int idStreaming;
    private String nome;
    private String siteOficial;

    public plataformaDeStreamingModel(String nome, String siteOficial) {
        this.nome = nome;
        this.siteOficial = siteOficial;
    }

    public int getIdStreaming() {
        return idStreaming;
    }

    public void setIdStreaming(int idStreaming) {
        this.idStreaming = idStreaming;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSiteOficial() {
        return siteOficial;
    }

    public void setSiteOficial(String siteOficial) {
        this.siteOficial = siteOficial;
    }
}