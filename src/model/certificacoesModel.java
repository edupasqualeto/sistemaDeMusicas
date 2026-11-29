package model;

public class certificacoesModel {

    private int idCertificacao;
    private String tipo;
    private String entidadeEmissora;

    public certificacoesModel(String tipo, String entidadeEmissora) {
        this.tipo = tipo;
        this.entidadeEmissora = entidadeEmissora;
    }

    public int getIdCertificacao() {
        return idCertificacao;
    }

    public void setIdCertificacao(int idCertificacao) {
        this.idCertificacao = idCertificacao;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEntidadeEmissora() {
        return entidadeEmissora;
    }

    public void setEntidadeEmissora(String entidadeEmissora) {
        this.entidadeEmissora = entidadeEmissora;
    }
}