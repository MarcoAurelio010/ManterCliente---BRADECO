package bradeco.cliente.service;

import bradeco.cliente.domain.Cliente;
import bradeco.cliente.domain.Endereco;
import bradeco.cliente.repository.IClienteRepository;
// O serviço depende da INTERFACE do repositório (DIP)

public class ClienteServiceImpl implements IClienteService {
    
    // Inversão de Dependência (DIP): depende da abstração IClienteRepository
    private final IClienteRepository clienteRepository;

    // Injeção de Dependência (Construtor)
    public ClienteServiceImpl(IClienteRepository repository) {
        this.clienteRepository = repository;
    }
    
    // Princípio da Responsabilidade Única (SRP): Lógica de "Manter Cliente"
    @Override
    public Cliente cadastrarOuAtualizarCliente(Cliente cliente) {
        if (cliente.getCpf() == null || cliente.getCpf().isEmpty()) {
            throw new IllegalArgumentException("CPF é obrigatório para cadastro.");
        }
        
        Cliente existente = clienteRepository.buscarPorCpf(cliente.getCpf());
        
        if (existente == null) {
            // Fluxo de Cadastro [cite: 49]
            System.out.println("Cliente " + cliente.getNomeCompleto() + " cadastrado com sucesso.");
            return clienteRepository.salvar(cliente);
        } else {
            // Fluxo de Alteração [cite: 49]
            existente.atualizarDados(cliente);
            System.out.println("Cliente " + existente.getNomeCompleto() + " atualizado com sucesso.");
            return clienteRepository.salvar(existente);
        }
    }
    
    @Override
    public Cliente buscarClientePorCpf(String cpf) {
        return clienteRepository.buscarPorCpf(cpf);
    }

    @Override
    public void adicionarEndereco(String cpf, Cliente novosDadosEndereco) {
        Cliente cliente = clienteRepository.buscarPorCpf(cpf);
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não encontrado.");
        }
        
        // Simplesmente copia o primeiro endereço para fins de demonstração
        if (!novosDadosEndereco.getEnderecos().isEmpty()) {
             Endereco novoEndereco = novosDadosEndereco.getEnderecos().get(0);
             cliente.adicionarEndereco(novoEndereco);
             clienteRepository.salvar(cliente); // Salva a alteração na lista em memória
             System.out.println("Novo endereço adicionado para o cliente " + cliente.getNomeCompleto());
        }
    }
}