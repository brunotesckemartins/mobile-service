class CarrinhoDeCompras {
    private val itens = mutableListOf<Pair<Produto, Int>>()

    fun adicionarProduto(produto: Produto, quantidade: Int) {
        val existente = itens.find { it.first.id == produto.id }
        if (existente != null) {
            val index = itens.indexOf(existente)
            itens[index] = Pair(produto, existente.second + quantidade)
        } else {
            itens.add(Pair(produto, quantidade))
        }
    }

    fun removerProduto(produto: Produto) {
        itens.removeAll { it.first.id == produto.id }
    }

    fun exibirCarrinho() {
        if (itens.isEmpty()) {
            println("O carrinho está vazio.")
            return
        }
        println("Produtos no carrinho:")
        for (item in itens) {
            println("Nome: ${item.first.nome} | Quantidade: ${item.second} | Preço: R$ ${item.first.preco} | Subtotal: R$ ${item.first.preco * item.second}")
        }
        println("Total do carrinho: R$ ${calcularTotal()}")
    }

    fun calcularTotal(): Double {
        return itens.sumOf { it.first.preco * it.second }
    }

    fun obterProdutos(): List<Pair<Produto, Int>> = itens.toList()

    fun limpar() {
        itens.clear()
    }
}