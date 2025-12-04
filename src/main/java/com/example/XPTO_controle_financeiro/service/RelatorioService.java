package com.example.XPTO_controle_financeiro.service;

import com.example.XPTO_controle_financeiro.dto.RelatorioClienteDTO;
import com.example.XPTO_controle_financeiro.entity.Cliente;
import com.example.XPTO_controle_financeiro.entity.Movimentacao;
import com.example.XPTO_controle_financeiro.repository.ClienteRepository;
import com.example.XPTO_controle_financeiro.repository.MovimentacaoRepository;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

@Service
public class RelatorioService {
    private final MovimentacaoRepository movRepo;
    private final ClienteRepository clienteRepo;
    private final DataSource dataSource;

    public RelatorioService(MovimentacaoRepository movRepo, ClienteRepository clienteRepo, DataSource dataSource) {
        this.movRepo = movRepo;
        this.clienteRepo = clienteRepo;
        this.dataSource = dataSource;
    }

    public RelatorioClienteDTO gerarRelatorio(Cliente cliente) {
        List<Movimentacao> movs = movRepo.findByContaClienteId(cliente.getId());
        double totalCred = movs.stream().filter(m -> "C".equals(m.getTipo())).mapToDouble(Movimentacao::getValor).sum();
        double totalDeb = movs.stream().filter(m -> "D".equals(m.getTipo())).mapToDouble(Movimentacao::getValor).sum();
        double saldoAtual = totalCred - totalDeb;
        double valorXPTO = chamarFunctionCalculo(cliente.getId());
        return new RelatorioClienteDTO(cliente.getNome(), cliente.getTipo(), cliente.getDataCadastro(),
                totalCred, totalDeb, movs.size(), valorXPTO, saldoAtual);
    }

    public List<RelatorioClienteDTO> gerarRelatoriaTodos() {
        List<Cliente> clientes = clienteRepo.findAll();
        List<RelatorioClienteDTO> relatorios = new ArrayList<>();
        for (Cliente cliente : clientes) {
            relatorios.add(gerarRelatorio(cliente));
        }
        return relatorios;
    }

    private double chamarFunctionCalculo(Long clienteId) {
        try (Connection conn = dataSource.getConnection();
             CallableStatement cs = conn.prepareCall("{ ? = call CALCULAR_VALOR_MOVIMENTACOES(?) }")) {
            cs.registerOutParameter(1, Types.NUMERIC);
            cs.setLong(2, clienteId);
            cs.execute();
            return cs.getDouble(1);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao chamar função PL-SQL: " + e.getMessage(), e);
        }
    }
}
