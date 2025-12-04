package com.example.XPTO_controle_financeiro.dto;

import lombok.Data;

@Data
public class ClienteDTO {
    private String nome;
    private String tipo;
    private String cpf;
    private String cnpj;
    private Double valorInicial;
}
