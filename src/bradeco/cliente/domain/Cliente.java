package bradeco.cliente.domain;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Pessoa {
    private String email;
    private String telefone;
    private List<Endereco> enderecos; // Cliente pode ter um ou mais endereços 
    
    // Construtor
    public Cliente(String nomeCompleto, String cpf, String dataNascimento, String email, String telefone) {
        super(nomeCompleto, cpf, dataNascimento);
        this.email = email;
        this.telefone = telefone;
        this.enderecos = new ArrayList<>();
    }
    
    // Getters e Setters específicos
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
    public List<Endereco> getEnderecos() { return enderecos; }

    public void setEmail(String email) { this.email = email; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void adicionarEndereco(Endereco endereco) { this.enderecos.add(endereco); }
    
    // Simplificação do método de atualização (LSP - Liskov Substitution Principle)
    public void atualizarDados(Cliente novosDados) {
        this.setNomeCompleto(novosDados.getNomeCompleto());
        this.setDataNascimento(novosDados.getDataNascimento());
        this.setEmail(novosDados.getEmail());
        this.setTelefone(novosDados.getTelefone());
        // Endereços podem ser atualizados separadamente
    }
}