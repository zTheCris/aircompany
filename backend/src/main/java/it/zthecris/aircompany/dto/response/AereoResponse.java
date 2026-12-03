package it.zthecris.aircompany.dto.response;

public class    AereoResponse {
    private Integer id;
    private String produttore;
    private String nome;
    private Long peso;
    private Integer numeroPosti;
    private String codiceRegistrazione;
    private Integer autonomia;

    public AereoResponse(Integer id, String produttore, String nome, Long peso, Integer numeroPosti, String codiceRegistrazione, Integer autonomia) {
        this.id = id;
        this.produttore = produttore;
        this.nome = nome;
        this.peso = peso;
        this.numeroPosti = numeroPosti;
        this.codiceRegistrazione = codiceRegistrazione;
        this.autonomia = autonomia;
    }

    public AereoResponse() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProduttore() {
        return produttore;
    }

    public void setProduttore(String produttore) {
        this.produttore = produttore;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getPeso() {
        return peso;
    }

    public void setPeso(Long peso) {
        this.peso = peso;
    }

    public Integer getNumeroPosti() {
        return numeroPosti;
    }

    public void setNumeroPosti(Integer numeroPosti) {
        this.numeroPosti = numeroPosti;
    }

    public String getCodiceRegistrazione() {
        return codiceRegistrazione;
    }

    public void setCodiceRegistrazione(String codiceRegistrazione) {
        this.codiceRegistrazione = codiceRegistrazione;
    }

    public Integer getAutonomia() {
        return autonomia;
    }

    public void setAutonomia(Integer autonomia) {
        this.autonomia = autonomia;
    }
}
