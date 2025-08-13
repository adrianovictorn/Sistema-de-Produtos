package github.io.adrianovictorn.sistema_pedido.dto.Produto;

import java.math.BigDecimal;
import java.util.UUID;

import github.io.adrianovictorn.sistema_pedido.entity.Produto;

public record ProdutoViewDTO(
    UUID id,
    String nome,
    String descricao,
    BigDecimal valor
) {
    public static ProdutoViewDTO fromdto (Produto produto){
        return new ProdutoViewDTO(
            produto.getId(),
            produto.getNomeProduto(),
            produto.getDescricao(), 
            produto.getValor()
            );
    }
}
