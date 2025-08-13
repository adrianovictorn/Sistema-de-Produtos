package github.io.adrianovictorn.sistema_pedido.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import github.io.adrianovictorn.sistema_pedido.dto.Produto.ProdutoCreateDTO;
import github.io.adrianovictorn.sistema_pedido.dto.Produto.ProdutoListDTO;
import github.io.adrianovictorn.sistema_pedido.dto.Produto.ProdutoUpdateDTO;
import github.io.adrianovictorn.sistema_pedido.dto.Produto.ProdutoViewDTO;
import github.io.adrianovictorn.sistema_pedido.service.ProdutoService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/produto")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173") 

public class ProdutoController {
    
    private final ProdutoService service;

    @PostMapping
    public ResponseEntity<ProdutoViewDTO> cadastrarProduto(@RequestBody ProdutoCreateDTO dto){
        ProdutoViewDTO viewDTO = service.cadastrarProduto(dto);
        return ResponseEntity.ok(viewDTO);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoListDTO>> listarProdutos(){
        return ResponseEntity.ok(service.listarProdutos());
    }

    @PutMapping("{id}")
    public ResponseEntity<ProdutoViewDTO> atualizarProduto(@RequestBody ProdutoUpdateDTO dto, @PathVariable UUID id){
      return ResponseEntity.ok(service.atualizarProduto(dto, id));  
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable UUID id){
        service.deletarProduto(id);
        return ResponseEntity.noContent().build();

    }
}
