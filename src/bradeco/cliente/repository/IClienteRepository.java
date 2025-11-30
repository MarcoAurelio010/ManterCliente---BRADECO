package bradeco.cliente.repository;

import java.util.List;

import bradeco.cliente.domain.Cliente;

// Interface define o contrato de persistência.
// Alta coesão (SRP) e Inversão de Dependência (DIP): a lógica de negócio (Service)
// dependerá desta abstração, e não da implementação concreta.
public interface IClienteRepository {
    Cliente salvar(Cliente cliente);
    Cliente buscarPorCpf(String cpf);
    List<Cliente> buscarTodos(); // Adicionado para demonstração
}