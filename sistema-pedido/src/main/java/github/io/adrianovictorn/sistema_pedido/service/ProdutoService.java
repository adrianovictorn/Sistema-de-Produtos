package github.io.adrianovictorn.sistema_pedido.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import github.io.adrianovictorn.sistema_pedido.dto.Produto.ProdutoCreateDTO;
import github.io.adrianovictorn.sistema_pedido.dto.Produto.ProdutoListDTO;
import github.io.adrianovictorn.sistema_pedido.dto.Produto.ProdutoUpdateDTO;
import github.io.adrianovictorn.sistema_pedido.dto.Produto.ProdutoViewDTO;
import github.io.adrianovictorn.sistema_pedido.entity.Produto;
import github.io.adrianovictorn.sistema_pedido.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoService {
    
    private final ProdutoRepository repository;
    
    public ProdutoViewDTO cadastrarProduto(ProdutoCreateDTO dto){
        Produto novoProduto = new Produto();
        novoProduto.setNomeProduto(dto.nome());
        novoProduto.setDescricao(dto.descricao());
        novoProduto.setValor(dto.valor());
        
        repository.save(novoProduto);

        return ProdutoViewDTO.fromdto(novoProduto);
    }


    public List<ProdutoListDTO> listarProdutos(){
        List<Produto> lista = repository.findAll();
        List<ProdutoListDTO> ListViewDTO = lista.stream().map(ProdutoListDTO::fromDTO).toList();
        return ListViewDTO;
    }

    public ProdutoViewDTO atualizarProduto(ProdutoUpdateDTO dto, UUID id){
        Produto produtoExistente = repository.findById(id).orElseThrow(() -> new RuntimeException("Produto não cadastrado !"));
        produtoExistente.setNomeProduto(dto.nome());
        produtoExistente.setDescricao(dto.descricao());
        produtoExistente.setValor(dto.valor());

        repository.save(produtoExistente);
        return ProdutoViewDTO.fromdto(produtoExistente);
    }

    public void deletarProduto(UUID id){
        Produto produto = repository.findById(id).orElseThrow(() -> new RuntimeException("Produto não cadastrado !"));
        repository.delete(produto);
    }
}
