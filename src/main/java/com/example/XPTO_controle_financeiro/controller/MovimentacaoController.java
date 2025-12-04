package com.example.XPTO_controle_financeiro.controller;

import com.example.XPTO_controle_financeiro.dto.MovimentacaoDTO;
import com.example.XPTO_controle_financeiro.entity.Movimentacao;
import com.example.XPTO_controle_financeiro.service.MovimentacaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimentacoes")
@Tag(name = "Movimentações", description = "Endpoints para gerenciamento de movimentações financeiras")
public class MovimentacaoController {
    private final MovimentacaoService movimentacaoService;

    public MovimentacaoController(MovimentacaoService movimentacaoService) {
        this.movimentacaoService = movimentacaoService;
    }

    @PostMapping
    @Operation(summary = "Criar movimentação", description = "Registra uma nova movimentação (crédito ou débito) em uma conta")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Movimentação criada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public ResponseEntity<Movimentacao> criar(@RequestBody MovimentacaoDTO dto) {
        try {
            Movimentacao mov = movimentacaoService.criarMovimentacao(dto);
            return ResponseEntity.status(201).body(mov);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    @Operation(summary = "Listar movimentações", description = "Retorna todas as movimentações registradas")
    @ApiResponse(responseCode = "200", description = "Lista de movimentações")
    public ResponseEntity<List<Movimentacao>> listar() {
        return ResponseEntity.ok(movimentacaoService.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar movimentação por ID", description = "Retorna uma movimentação específica pelo ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Movimentação encontrada"),
            @ApiResponse(responseCode = "404", description = "Movimentação não encontrada")
    })
    public ResponseEntity<Movimentacao> buscar(@PathVariable @Parameter(description = "ID da movimentação") Long id) {
        try {
            Movimentacao mov = movimentacaoService.buscar(id);
            return ResponseEntity.ok(mov);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/cliente/{clienteId}")
    @Operation(summary = "Listar movimentações por cliente", description = "Retorna todas as movimentações de um cliente")
    @ApiResponse(responseCode = "200", description = "Lista de movimentações do cliente")
    public ResponseEntity<List<Movimentacao>> listarPorCliente(@PathVariable @Parameter(description = "ID do cliente") Long clienteId) {
        return ResponseEntity.ok(movimentacaoService.listarPorCliente(clienteId));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar movimentação", description = "Remove uma movimentação do sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Movimentação deletada"),
            @ApiResponse(responseCode = "404", description = "Movimentação não encontrada")
    })
    public ResponseEntity<Void> deletar(@PathVariable @Parameter(description = "ID da movimentação") Long id) {
        try {
            movimentacaoService.deletarMovimentacao(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

