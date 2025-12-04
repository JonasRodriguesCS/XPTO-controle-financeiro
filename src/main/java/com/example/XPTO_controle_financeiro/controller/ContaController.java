package com.example.XPTO_controle_financeiro.controller;

import com.example.XPTO_controle_financeiro.dto.ContaDTO;
import com.example.XPTO_controle_financeiro.entity.Conta;
import com.example.XPTO_controle_financeiro.service.ContaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contas")
@Tag(name = "Contas", description = "Endpoints para gerenciamento de contas bancárias")
public class ContaController {
    private final ContaService contaService;

    public ContaController(ContaService contaService) {
        this.contaService = contaService;
    }

    @PostMapping
    @Operation(summary = "Criar nova conta", description = "Cria uma nova conta bancária para um cliente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Conta criada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public ResponseEntity<Conta> criar(@RequestBody ContaDTO dto) {
        try {
            Conta conta = contaService.criarConta(dto);
            return ResponseEntity.status(201).body(conta);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    @Operation(summary = "Listar contas", description = "Retorna todas as contas cadastradas")
    @ApiResponse(responseCode = "200", description = "Lista de contas")
    public ResponseEntity<List<Conta>> listar() {
        return ResponseEntity.ok(contaService.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar conta por ID", description = "Retorna uma conta específica pelo ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Conta encontrada"),
            @ApiResponse(responseCode = "404", description = "Conta não encontrada")
    })
    public ResponseEntity<Conta> buscar(@PathVariable @Parameter(description = "ID da conta") Long id) {
        try {
            Conta conta = contaService.buscar(id);
            return ResponseEntity.ok(conta);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/cliente/{clienteId}")
    @Operation(summary = "Listar contas por cliente", description = "Retorna todas as contas de um cliente específico")
    @ApiResponse(responseCode = "200", description = "Lista de contas do cliente")
    public ResponseEntity<List<Conta>> listarPorCliente(@PathVariable @Parameter(description = "ID do cliente") Long clienteId) {
        return ResponseEntity.ok(contaService.listarPorCliente(clienteId));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar conta", description = "Atualiza dados da conta (se sem movimentações)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Conta atualizada"),
            @ApiResponse(responseCode = "400", description = "Não é permitido alterar conta com movimentações")
    })
    public ResponseEntity<Conta> atualizar(@PathVariable @Parameter(description = "ID da conta") Long id, @RequestBody ContaDTO dto) {
        try {
            Conta conta = contaService.atualizarConta(id, dto);
            return ResponseEntity.ok(conta);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar conta", description = "Realiza exclusão lógica da conta (soft delete)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Conta deletada"),
            @ApiResponse(responseCode = "404", description = "Conta não encontrada")
    })
    public ResponseEntity<Void> deletar(@PathVariable @Parameter(description = "ID da conta") Long id) {
        try {
            contaService.deletarContaLogica(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

