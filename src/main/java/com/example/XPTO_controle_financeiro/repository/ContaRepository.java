package com.example.XPTO_controle_financeiro.repository;

import com.example.XPTO_controle_financeiro.entity.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContaRepository extends JpaRepository<Conta, Long> {
    List<Conta> findByClienteId(Long clienteId);
}
