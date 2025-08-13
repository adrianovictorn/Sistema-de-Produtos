package github.io.adrianovictorn.sistema_pedido.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import github.io.adrianovictorn.sistema_pedido.entity.Empresa;

public interface EmpresaRepository extends JpaRepository<Empresa, UUID> {
    
}
