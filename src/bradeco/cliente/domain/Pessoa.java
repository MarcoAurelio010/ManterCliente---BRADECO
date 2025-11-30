package bradeco.cliente.domain;

public abstract class Pessoa { // Classe Abstrata base para Cliente e Funcionario
    private String nomeCompleto;
    private String cpf;
    private String dataNascimento; // Simplificado como String
    
    // Construtor, Getters e Setters
    public Pessoa(String nomeCompleto, String cpf, String dataNascimento) {
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public String getNomeCompleto() { return nomeCompleto; }
    public String getCpf() { return cpf; }
    public String getDataNascimento() { return dataNascimento; }

    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }
}