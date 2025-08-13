package github.io.adrianovictorn.sistema_pedido.service;

import java.util.UUID;


import org.springframework.stereotype.Service;

import github.io.adrianovictorn.sistema_pedido.dto.Empresa.EmpresaCreateDTO;
import github.io.adrianovictorn.sistema_pedido.dto.Empresa.EmpresaUpdateDTO;
import github.io.adrianovictorn.sistema_pedido.dto.Empresa.EmpresaViewDTO;
import github.io.adrianovictorn.sistema_pedido.entity.Empresa;
import github.io.adrianovictorn.sistema_pedido.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmpresaService { 

    private final EmpresaRepository repository;

    public EmpresaViewDTO cadastrarEmpresa (EmpresaCreateDTO dto){
        Empresa novaEmpresa = new Empresa();

        novaEmpresa.setNomeEmpresa(dto.nome());
        novaEmpresa.setDescricao(dto.descricao());
        
        repository.save(novaEmpresa);
        return EmpresaViewDTO.fromDTO(novaEmpresa);
    }

    public EmpresaViewDTO atualizarEmpresa(EmpresaUpdateDTO dto, UUID id){
        Empresa empresaExistente = repository.findById(id).orElseThrow(() -> new RuntimeException("Empresa não encontrada !"));
        empresaExistente.setNomeEmpresa(dto.nome());
        empresaExistente.setDescricao(dto.descricao());
        
        repository.save(empresaExistente);
        return EmpresaViewDTO.fromDTO(empresaExistente);
    }

    public void deletarEmpresa(UUID id){
        Empresa empresaExistente = repository.findById(id).orElseThrow(() -> new RuntimeException("Empresa não encontrada !"));
        repository.delete(empresaExistente);
    }
}
