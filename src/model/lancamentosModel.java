package model;

import java.sql.Date;

public class lancamentosModel {

    private int idLancamento;
    private String titulo;
    private Date dataLancamento;
    private String genero;
    private String capaUrl;
    private int tipoLancamento;
    private String tipoAlbum;
    private String conceito;
    private String versao;

    public lancamentosModel(String titulo, Date dataLancamento, String genero, String capaUrl,
                            int tipoLancamento, String tipoAlbum, String conceito, String versao) {
        this.titulo = titulo;
        this.dataLancamento = dataLancamento;
        this.genero = genero;
        this.capaUrl = capaUrl;
        this.tipoLancamento = tipoLancamento;
        this.tipoAlbum = tipoAlbum;
        this.conceito = conceito;
        this.versao = versao;
    }

    public int getIdLancamento() {
        return idLancamento;
    }

    public void setIdLancamento(int idLancamento) {
        this.idLancamento = idLancamento;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Date getDataLancamento() {
        return dataLancamento;
    }

    public void setDataLancamento(Date dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getCapaUrl() {
        return capaUrl;
    }

    public void setCapaUrl(String capaUrl) {
        this.capaUrl = capaUrl;
    }

    public int getTipoLancamento() {
        return tipoLancamento;
    }

    public void setTipoLancamento(int tipoLancamento) {
        this.tipoLancamento = tipoLancamento;
    }

    public String getTipoAlbum() {
        return tipoAlbum;
    }

    public void setTipoAlbum(String tipoAlbum) {
        this.tipoAlbum = tipoAlbum;
    }

    public String getConceito() {
        return conceito;
    }

    public void setConceito(String conceito) {
        this.conceito = conceito;
    }

    public String getVersao() {
        return versao;
    }

    public void setVersao(String versao) {
        this.versao = versao;
    }
}