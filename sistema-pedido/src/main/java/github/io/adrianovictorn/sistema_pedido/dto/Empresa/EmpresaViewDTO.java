package github.io.adrianovictorn.sistema_pedido.dto.Empresa;

import java.util.UUID;

import github.io.adrianovictorn.sistema_pedido.entity.Empresa;

public record EmpresaViewDTO(
    UUID id,
    String nome,
    String descricao
) {
    public static EmpresaViewDTO fromDTO(Empresa empresa){
        return new EmpresaViewDTO(empresa.getId(), empresa.getNomeEmpresa(), empresa.getDescricao());
    }
}
