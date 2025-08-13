package github.io.adrianovictorn.sistema_pedido.dto.Produto;

import java.math.BigDecimal;

public record ProdutoCreateDTO(
    String nome,
    String descricao,
    BigDecimal valor
) {
    
}
