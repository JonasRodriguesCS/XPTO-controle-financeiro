package com.example.XPTO_controle_financeiro.service;

import com.example.XPTO_controle_financeiro.dto.MovimentacaoDTO;
import com.example.XPTO_controle_financeiro.entity.Conta;
import com.example.XPTO_controle_financeiro.entity.Movimentacao;
import com.example.XPTO_controle_financeiro.repository.ContaRepository;
import com.example.XPTO_controle_financeiro.repository.MovimentacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class MovimentacaoService {
    private final MovimentacaoRepository movRepo;
    private final ContaRepository contaRepo;

    public MovimentacaoService(MovimentacaoRepository movRepo, ContaRepository contaRepo) {
        this.movRepo = movRepo;
        this.contaRepo = contaRepo;
    }

    public Movimentacao criarMovimentacao(MovimentacaoDTO dto) {
        if (!dto.getTipo().equals("C") && !dto.getTipo().equals("D")) {
            throw new IllegalArgumentException("Tipo deve ser C (crédito) ou D (débito)");
        }
        if (dto.getValor() <= 0) {
            throw new IllegalArgumentException("Valor deve ser maior que zero");
        }

        Conta conta = contaRepo.findById(dto.getContaId())
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        Movimentacao mov = new Movimentacao();
        mov.setConta(conta);
        mov.setTipo(dto.getTipo());
        mov.setValor(dto.getValor());
        mov.setData(new Date());

        return movRepo.save(mov);
    }

    public void deletarMovimentacao(Long id) {
        if (!movRepo.existsById(id)) {
            throw new RuntimeException("Movimentação não encontrada");
        }
        movRepo.deleteById(id);
    }

    public List<Movimentacao> listar() {
        return movRepo.findAll();
    }

    public Movimentacao buscar(Long id) {
        return movRepo.findById(id).orElseThrow(() -> new RuntimeException("Movimentação não encontrada"));
    }

    public List<Movimentacao> listarPorCliente(Long clienteId) {
        return movRepo.findByContaClienteId(clienteId);
    }
}
