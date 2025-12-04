package com.example.XPTO_controle_financeiro.service;

import com.example.XPTO_controle_financeiro.dto.ContaDTO;
import com.example.XPTO_controle_financeiro.entity.Cliente;
import com.example.XPTO_controle_financeiro.entity.Conta;
import com.example.XPTO_controle_financeiro.repository.ClienteRepository;
import com.example.XPTO_controle_financeiro.repository.ContaRepository;
import com.example.XPTO_controle_financeiro.repository.MovimentacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ContaService {
    private final ContaRepository contaRepo;
    private final ClienteRepository clienteRepo;
    private final MovimentacaoRepository movRepo;

    public ContaService(ContaRepository contaRepo, ClienteRepository clienteRepo, MovimentacaoRepository movRepo) {
        this.contaRepo = contaRepo;
        this.clienteRepo = clienteRepo;
        this.movRepo = movRepo;
    }

    public Conta criarConta(ContaDTO dto) {
        Cliente cliente = clienteRepo.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Conta conta = new Conta();
        conta.setCliente(cliente);
        conta.setNumeroConta(dto.getNumeroConta());
        conta.setAtiva(1);

        return contaRepo.save(conta);
    }

    public Conta atualizarConta(Long id, ContaDTO dto) {
        Conta conta = contaRepo.findById(id).orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        // Se tem movimentações, não permite alteração
        long countMov = movRepo.findByContaClienteId(conta.getCliente().getId()).size();
        if (countMov > 0) {
            throw new RuntimeException("Conta com movimentações não pode ser alterada");
        }

        conta.setNumeroConta(dto.getNumeroConta());
        return contaRepo.save(conta);
    }

    public void deletarContaLogica(Long id) {
        Conta conta = contaRepo.findById(id).orElseThrow(() -> new RuntimeException("Conta não encontrada"));
        conta.setAtiva(0);  // Exclusão lógica
        contaRepo.save(conta);
    }

    public void deletarConta(Long id) {
        if (!contaRepo.existsById(id)) {
            throw new RuntimeException("Conta não encontrada");
        }
        contaRepo.deleteById(id);
    }

    public List<Conta> listar() {
        return contaRepo.findAll();
    }

    public Conta buscar(Long id) {
        return contaRepo.findById(id).orElseThrow(() -> new RuntimeException("Conta não encontrada"));
    }

    public List<Conta> listarPorCliente(Long clienteId) {
        return contaRepo.findByClienteId(clienteId);
    }
}
