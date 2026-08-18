class Loja {
    val produtos = mutableListOf<Produto>()

    fun listarProdutos() {
        if (produtos.isEmpty()) {
            println("A loja não possui produtos disponíveis.")
            return
        }
        println("Produtos disponíveis na loja:")
        for (produto in produtos) {
            produto.exibirDetalhes()
        }
    }

    fun finalizarCompra(cliente: Cliente, carrinho: CarrinhoDeCompras) {
        val itens = carrinho.obterProdutos()
        if (itens.isEmpty()) {
            println("O carrinho está vazio.")
            return
        }
        for (item in itens) {
            if (item.first.estoque < item.second) {
                println("Estoque insuficiente para ${item.first.nome}. Compra cancelada.")
                return
            }
        }
        val total = carrinho.calcularTotal()
        if (cliente.saldo >= total) {
            cliente.saldo -= total
            for (item in itens) {
                item.first.estoque -= item.second
            }
            carrinho.limpar()
            println("Compra finalizada com sucesso! Total pago: R$ $total")
        } else {
            println("Saldo insuficiente. Compra cancelada.")
        }
    }
}