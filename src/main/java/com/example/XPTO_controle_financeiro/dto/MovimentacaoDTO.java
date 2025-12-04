package com.example.XPTO_controle_financeiro.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovimentacaoDTO {
    private Long contaId;
    private String tipo;
    private Double valor;
}
