package model;

public class artistasModel {

    private double idArtista;
    private String nomeArtista;
    private String paisOrigem;
    private int tipoArtista;
    private String cpf;
    private String nomeCivil;
    private String cnpj;
    private String razaoSocial;

    public artistasModel(String nomeArtista, String paisOrigem, int tipoArtista,
                         String cpf, String nomeCivil, String cnpj, String razaoSocial) {
        this.nomeArtista = nomeArtista;
        this.paisOrigem = paisOrigem;
        this.tipoArtista = tipoArtista;
        this.cpf = cpf;
        this.nomeCivil = nomeCivil;
        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
    }

    public double getIdArtista() {
        return idArtista;
    }

    public void setIdArtista(double idArtista) { this.idArtista = idArtista; }

    public String getNomeArtista() {
        return nomeArtista;
    }

    public void setNomeArtista(String nomeArtista) {
        this.nomeArtista = nomeArtista;
    }

    public String getPaisOrigem() {
        return paisOrigem;
    }

    public void setPaisOrigem(String paisOrigem) {
        this.paisOrigem = paisOrigem;
    }

    public int getTipoArtista() {
        return tipoArtista;
    }

    public void setTipoArtista(int tipoArtista) {
        this.tipoArtista = tipoArtista;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNomeCivil() {
        return nomeCivil;
    }

    public void setNomeCivil(String nomeCivil) {
        this.nomeCivil = nomeCivil;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }
}