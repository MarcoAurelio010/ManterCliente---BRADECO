package bradeco.cliente.service;

import bradeco.cliente.domain.Cliente;

// Define o contrato do Componente Cliente.
// Permite que o Componente Core dependa da abstração.
// Aberto/Fechado (OCP): Para adicionar uma nova forma de 'manter' o cliente,
// basta adicionar um novo método à interface (se não violar SRP).
public interface IClienteService {
    Cliente cadastrarOuAtualizarCliente(Cliente cliente);
    Cliente buscarClientePorCpf(String cpf);
    void adicionarEndereco(String cpf, Cliente novosDadosEndereco);
}