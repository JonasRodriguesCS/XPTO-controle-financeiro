package com.example.XPTO_controle_financeiro.controller;

import com.example.XPTO_controle_financeiro.dto.ClienteDTO;
import com.example.XPTO_controle_financeiro.dto.RelatorioClienteDTO;
import com.example.XPTO_controle_financeiro.entity.Cliente;
import com.example.XPTO_controle_financeiro.service.ClienteService;
import com.example.XPTO_controle_financeiro.service.RelatorioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Clientes", description = "Endpoints para gerenciamento de clientes")
public class ClienteController {
    private final ClienteService clienteService;
    private final RelatorioService relatorioService;

    public ClienteController(ClienteService clienteService, RelatorioService relatorioService) {
        this.clienteService = clienteService;
        this.relatorioService = relatorioService;
    }

    @PostMapping
    @Operation(summary = "Criar novo cliente", description = "Cria um novo cliente (PF ou PJ) com conta e movimentação inicial")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Cliente criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public ResponseEntity<Cliente> criar(@RequestBody ClienteDTO dto) {
        try {
            Cliente cliente = clienteService.criarCliente(dto);
            return ResponseEntity.status(201).body(cliente);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    @Operation(summary = "Listar clientes", description = "Retorna lista de todos os clientes cadastrados")
    @ApiResponse(responseCode = "200", description = "Lista de clientes")
    public ResponseEntity<List<Cliente>> listar() {
        return ResponseEntity.ok(clienteService.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar cliente por ID", description = "Retorna um cliente específico pelo ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public ResponseEntity<Cliente> buscar(@PathVariable @Parameter(description = "ID do cliente") Long id) {
        try {
            Cliente cliente = clienteService.buscar(id);
            return ResponseEntity.ok(cliente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar cliente", description = "Atualiza dados do cliente (CPF/CNPJ apenas)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cliente atualizado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public ResponseEntity<Cliente> atualizar(@PathVariable @Parameter(description = "ID do cliente") Long id, @RequestBody ClienteDTO dto) {
        try {
            Cliente cliente = clienteService.atualizarCliente(id, dto);
            return ResponseEntity.ok(cliente);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar cliente", description = "Remove um cliente do sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Cliente deletado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public ResponseEntity<Void> deletar(@PathVariable @Parameter(description = "ID do cliente") Long id) {
        try {
            clienteService.deletarCliente(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}/relatorio")
    @Operation(summary = "Gerar relatório do cliente", description = "Gera relatório de saldo e movimentações de um cliente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Relatório gerado"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    public ResponseEntity<RelatorioClienteDTO> relatorio(@PathVariable @Parameter(description = "ID do cliente") Long id) {
        try {
            Cliente cliente = clienteService.buscar(id);
            RelatorioClienteDTO rel = relatorioService.gerarRelatorio(cliente);
            return ResponseEntity.ok(rel);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/relatorio/todos")
    public ResponseEntity<List<RelatorioClienteDTO>> relatoriaTodos() {
        return ResponseEntity.ok(relatorioService.gerarRelatoriaTodos());
    }
}

