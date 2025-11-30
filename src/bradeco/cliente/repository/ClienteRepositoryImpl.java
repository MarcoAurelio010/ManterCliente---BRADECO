package bradeco.cliente.repository;

import bradeco.cliente.domain.Cliente;
import java.util.ArrayList;
import java.util.List;

public class ClienteRepositoryImpl implements IClienteRepository {
    // Simulação de banco de dados em memória
    private static final List<Cliente> DB_CLIENTES = new ArrayList<>();

    @Override
    public Cliente salvar(Cliente cliente) {
        Cliente existente = buscarPorCpf(cliente.getCpf());
        if (existente == null) {
            DB_CLIENTES.add(cliente); // Cadastro
            return cliente;
        } else {
            // Atualiza o existente (depende da lógica de atualização)
            existente.atualizarDados(cliente); // Atualização
            return existente;
        }
    }

    @Override
    public Cliente buscarPorCpf(String cpf) {
        return DB_CLIENTES.stream()
                .filter(c -> c.getCpf().equals(cpf))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Cliente> buscarTodos() {
        return new ArrayList<>(DB_CLIENTES);
    }
}