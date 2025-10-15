package br.com.fiap.entities;

public class Endereco {
    private String logradouro;
    private int numero;
    private String cep;
    private String cidade;
    private String bairro;

    public Endereco() {
    }

    public Endereco(String logradouro, int numero, String cep, String cidade, String bairro) {
        this.logradouro = logradouro;
        this.numero = numero;
        this.cep = cep;
        this.cidade = cidade;
        this.bairro = bairro;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    @Override
    public String toString() {
        return "Endereco{" +
                "\n\nlogradouro='" + logradouro + '\'' +
                "\nnumero=" + numero +
                "\ncep='" + cep + '\'' +
                "\ncidade='" + cidade + '\'' +
                "\nbairro='" + bairro + '\'' +
                '}';
    }
}
