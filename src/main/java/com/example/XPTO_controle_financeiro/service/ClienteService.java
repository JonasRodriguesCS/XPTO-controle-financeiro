package com.example.XPTO_controle_financeiro.service;

import com.example.XPTO_controle_financeiro.dto.ClienteDTO;
import com.example.XPTO_controle_financeiro.entity.Cliente;
import com.example.XPTO_controle_financeiro.entity.Conta;
import com.example.XPTO_controle_financeiro.entity.Movimentacao;
import com.example.XPTO_controle_financeiro.repository.ClienteRepository;
import com.example.XPTO_controle_financeiro.repository.ContaRepository;
import com.example.XPTO_controle_financeiro.repository.MovimentacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ClienteService {
    private final ClienteRepository clienteRepo;
    private final ContaRepository contaRepo;
    private final MovimentacaoRepository movRepo;

    public ClienteService(ClienteRepository clienteRepo, ContaRepository contaRepo, MovimentacaoRepository movRepo) {
        this.clienteRepo = clienteRepo;
        this.contaRepo = contaRepo;
        this.movRepo = movRepo;
    }

    public Cliente criarCliente(ClienteDTO dto) {
        if (dto.getNome() == null || dto.getNome().isEmpty()) {
            throw new IllegalArgumentException("Nome do cliente é obrigatório");
        }
        if (dto.getTipo() == null || (!dto.getTipo().equals("PF") && !dto.getTipo().equals("PJ"))) {
            throw new IllegalArgumentException("Tipo deve ser PF ou PJ");
        }
        Cliente cliente = new Cliente();
        cliente.setNome(dto.getNome());
        cliente.setTipo(dto.getTipo());
        cliente.setCpf(dto.getCpf());
        cliente.setCnpj(dto.getCnpj());
        cliente.setDataCadastro(new Date());
        cliente = clienteRepo.save(cliente);

        // Criar conta padrão
        Conta conta = new Conta();
        conta.setCliente(cliente);
        conta.setNumeroConta("001");
        conta.setAtiva(1);
        conta = contaRepo.save(conta);

        // Criar movimentação inicial
        Movimentacao inicial = new Movimentacao();
        inicial.setConta(conta);
        inicial.setTipo("C");
        double valor = dto.getValorInicial() != null ? dto.getValorInicial() : 0.0;
        inicial.setValor(valor);
        inicial.setData(new Date());
        movRepo.save(inicial);

        return cliente;
    }

    public Cliente atualizarCliente(Long id, ClienteDTO dto) {
        Cliente cliente = clienteRepo.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        // Não permite alterar nome e data de cadastro para manter histórico
        cliente.setTipo(dto.getTipo());
        cliente.setCpf(dto.getCpf());
        cliente.setCnpj(dto.getCnpj());

        return clienteRepo.save(cliente);
    }

    public void deletarCliente(Long id) {
        if (!clienteRepo.existsById(id)) {
            throw new RuntimeException("Cliente não encontrado");
        }
        clienteRepo.deleteById(id);
    }

    public List<Cliente> listar() {
        return clienteRepo.findAll();
    }

    public Cliente buscar(Long id) {
        return clienteRepo.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }

    public Optional<Cliente> buscarPorCpf(String cpf) {
        return clienteRepo.findByCpf(cpf);
    }

    public Optional<Cliente> buscarPorCnpj(String cnpj) {
        return clienteRepo.findByCnpj(cnpj);
    }
}
