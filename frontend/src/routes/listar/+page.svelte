<script lang="ts">
	import { onMount } from "svelte";


    const baseUrl = "http://localhost:8080/api"
    let items: Produto[] = [];
    let nomeProduto = '';
    let descricaoProduto = '';
    let novoProduto = '';
    let novoDescricaoProduto = '' ;
    let  novoValorProduto: number = 0;
    let valor: number;
    let produtoId : string | null = null;

    interface Produto{
        id: string,
        nome: string,
        descricao: string,
        valor: number
    }

    async function listarProdutos() {
        try{

            const res = await fetch(`${baseUrl}/produto`, {
                method: "GET",
                headers: {"Content-Type" : "application/json",
                }
            })
            
            if(!res.ok){
                throw new Error("Dados não foram recebidos")
            }

            items = await res.json();
        }catch(err){
            throw new Error('Erro em conexão com o servidor !');
        }
        
    }

    async function cadastrar() {


       const payload = {
        nome: novoProduto,
        descricao: novoDescricaoProduto,
        valor: novoValorProduto
       }
        try{
            const res = await fetch(`${baseUrl}/produto`, {
                method: "POST",
                headers: {"Content-Type": "application/json",
                   
                },
                body: JSON.stringify(payload)
            })

            if(!res.ok){
                alert("Não foi possivel cadastrar esse produto")
            }

            const data = await res.json();

            console.log("Produto cadastrado com sucesso: ", data);
            await listarProdutos();
            limpar();
       }catch(err){
        throw new Error('Erro ao se conectar ao servidor !')
       } 
    }

    async function atualizarCadastro(event: Event, id: string){
        try{
            const payload = {
                nome: nomeProduto,
                descricao: descricaoProduto,
                valor: valor
            }
    
            const res = await fetch(`${baseUrl}/produto/${id}`,{
                method: "PUT",
                headers: {"Content-Type" : "application/json"},
                body: JSON.stringify(payload)
                }
            )

            if(!res.ok){
                throw new Error("Erro ao enviar dados")
            }

            const data = await res.json();
            console.log("Os dados foram atualizados com sucesso !", data)
            await listarProdutos()
            limpar();
        } catch(err){
            throw new Error('Error ao se conectar com o servidor')
        }
        
    }

    function editarCadastro(id: string, produtos: Produto){
        produtoId = id;
        nomeProduto = produtos.nome;
        descricaoProduto =  produtos.descricao;
        valor = produtos.valor;
    }

    function limpar(){
        produtoId = null;
       nomeProduto = '';
       descricaoProduto = '';
       valor = 0 ;
       novoProduto = '';
       novoDescricaoProduto = '';
       novoValorProduto = 0
    }

    onMount(listarProdutos)
</script>

<div class="bg-red-300">
    {#each items as produtos}
        <div>
            <span>{produtos.nome}</span>
            <span>{produtos.descricao}</span>
            <span>{produtos.valor}</span>

            {#if produtoId === produtos.id}
            <form on:submit|preventDefault={(event) => atualizarCadastro(event,produtos.id)}>
                
                <input type="text" bind:value={nomeProduto}>
                <input type="text" bind:value={descricaoProduto}>
                <input type="text" bind:value={valor}>

                <button type="submit">Enviar</button>
            </form>    

                {:else}
                <button on:click={() => editarCadastro(produtos.id, produtos)}>Editar</button>
 
            {/if}
            </div>
    {/each}
</div>


<form on:submit|preventDefault={cadastrar}>
    <input type="text" bind:value={novoProduto}>
    <input type="text" bind:value={novoDescricaoProduto}>
    <input type="text" bind:value={novoValorProduto}>

    <button type="submit">Enviar cadastro</button>
</form>