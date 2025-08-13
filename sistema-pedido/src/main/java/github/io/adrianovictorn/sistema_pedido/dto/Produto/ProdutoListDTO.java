package github.io.adrianovictorn.sistema_pedido.dto.Produto;

import java.math.BigDecimal;
import java.util.UUID;

import github.io.adrianovictorn.sistema_pedido.entity.Produto;

public record ProdutoListDTO(
    UUID id,
    String nome,
    String descricao,
    BigDecimal valor
) {
    public static ProdutoListDTO fromDTO(Produto produto){
        return new ProdutoListDTO(
            produto.getId(), 
            produto.getNomeProduto(),
            produto.getDescricao(),
            produto.getValor());
    }
}
