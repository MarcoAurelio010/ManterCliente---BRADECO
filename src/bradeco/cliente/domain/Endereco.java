package bradeco.cliente.domain;

public class Endereco {
    private String logradouro;
    private String cep;
    private String cidade;
    private String estado;
    
    // Construtor, Getters e Setters
    public Endereco(String logradouro, String cep, String cidade, String estado) {
        this.logradouro = logradouro;
        this.cep = cep;
        this.cidade = cidade;
        this.estado = estado;
    }

    public String getLogradouro() { return logradouro; }
    public String getCep() { return cep; }
    public String getCidade() { return cidade; }
    public String getEstado() { return estado; }

    public void setLogradouro(String logradouro) { this.logradouro = logradouro; }
    public void setCep(String cep) { this.cep = cep; }
    public void setCidade(String cidade) { this.cidade = cidade; }
    public void setEstado(String estado) { this.estado = estado; }
}