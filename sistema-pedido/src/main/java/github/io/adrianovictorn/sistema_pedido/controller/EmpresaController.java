package github.io.adrianovictorn.sistema_pedido.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import github.io.adrianovictorn.sistema_pedido.dto.Empresa.EmpresaCreateDTO;
import github.io.adrianovictorn.sistema_pedido.dto.Empresa.EmpresaUpdateDTO;
import github.io.adrianovictorn.sistema_pedido.dto.Empresa.EmpresaViewDTO;
import github.io.adrianovictorn.sistema_pedido.service.EmpresaService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/empresa")
@CrossOrigin( origins =  "http://localhost:5173")
public class EmpresaController {
    
    private final EmpresaService service;

    @PostMapping
    public ResponseEntity<EmpresaViewDTO> cadastrarEmpresa(@RequestBody EmpresaCreateDTO dto){
        return ResponseEntity.ok(service.cadastrarEmpresa(dto));
    }

    @PutMapping("{id}")
    public ResponseEntity<EmpresaViewDTO> atualizarEmpresa(@RequestBody EmpresaUpdateDTO dto, @PathVariable UUID id){
        return ResponseEntity.ok(service.atualizarEmpresa(dto, id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletarEmpresa(@PathVariable UUID id){
        service.deletarEmpresa(id);
        return ResponseEntity.noContent().build();
    }
}
