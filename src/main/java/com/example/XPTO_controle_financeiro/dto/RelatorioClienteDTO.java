package com.example.XPTO_controle_financeiro.dto;

import java.util.Date;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data // Inclui Getter, Setter, ToString, EqualsAndHashCode
@NoArgsConstructor // Gera o construtor padrão (sem argumentos)
@AllArgsConstructor // Gera o construtor com todos os argumentos
public class RelatorioClienteDTO {
    private String nome;
    private String tipo;
    private Date clienteDesde;
    private Double totalCreditos;
    private Double totalDebitos;
    private Integer totalMovimentacoes;
    private Double valorPagoXPTO;
    private Double saldoAtual;
}
