fun main() {
    val loja = Loja()
    val cliente = Cliente(1, "Maria", 0.0)
    val carrinho = CarrinhoDeCompras()
    var ultimoId = 0

    while (true) {
        println("\n===== LOJA =====")
        println("1. Adicionar produto")
        println("2. Listar produtos")
        println("3. Adicionar saldo ao cliente")
        println("4. Ver saldo do cliente")
        println("5. Adicionar produto ao carrinho")
        println("6. Remover produto do carrinho")
        println("7. Ver carrinho")
        println("8. Finalizar compra")
        println("0. Sair")
        print("Escolha uma opção: ")

        when (readln().trim()) {
            "1" -> {
                print("Nome do produto: ")
                val nome = readln().trim()
                if (nome.isEmpty()) {
                    println("Nome não pode ser vazio.")
                    continue
                }
                print("Preço (R$): ")
                val preco = readln().trim().toDoubleOrNull()
                if (preco == null || preco < 0) {
                    println("Preço inválido.")
                    continue
                }
                print("Quantidade em estoque: ")
                val estoque = readln().trim().toIntOrNull()
                if (estoque == null || estoque < 0) {
                    println("Estoque inválido.")
                    continue
                }
                ultimoId++
                loja.produtos.add(Produto(ultimoId, nome, preco, estoque))
                println("Produto \"$nome\" adicionado com sucesso!")
            }

            "2" -> loja.listarProdutos()

            "3" -> {
                print("Valor para adicionar ao saldo (R$): ")
                val valor = readln().trim().toDoubleOrNull()
                if (valor == null || valor < 0) {
                    println("Valor inválido.")
                    continue
                }
                cliente.adicionarSaldo(valor)
                println("Saldo atualizado: R$ ${cliente.saldo}")
            }

            "4" -> println("Saldo do cliente ${cliente.nome}: R$ ${cliente.saldo}")

            "5" -> {
                if (loja.produtos.isEmpty()) {
                    println("A loja não possui produtos. Adicione um primeiro (opção 1).")
                    continue
                }
                println("Produtos disponíveis:")
                loja.produtos.forEachIndexed { index, produto ->
                    println("${index + 1}. ${produto.nome} - R$ ${produto.preco} (estoque: ${produto.estoque})")
                }
                print("Escolha o número do produto: ")
                val numero = readln().trim().toIntOrNull()
                val produto = numero?.let { loja.produtos.getOrNull(it - 1) }
                if (produto == null) {
                    println("Número inválido.")
                    continue
                }
                print("Quantidade (máximo ${produto.estoque}): ")
                val quantidade = readln().trim().toIntOrNull()
                if (quantidade == null || quantidade <= 0 || quantidade > produto.estoque) {
                    println("Quantidade inválida.")
                    continue
                }
                carrinho.adicionarProduto(produto, quantidade)
                println("${quantidade}x ${produto.nome} adicionado ao carrinho.")
                carrinho.exibirCarrinho()
            }

            "6" -> {
                val itens = carrinho.obterProdutos()
                if (itens.isEmpty()) {
                    println("O carrinho está vazio.")
                    continue
                }
                println("Itens no carrinho:")
                itens.forEachIndexed { index, item ->
                    println("${index + 1}. ${item.first.nome} - ${item.second}x (R$ ${item.first.preco})")
                }
                print("Escolha o número do item a remover: ")
                val numero = readln().trim().toIntOrNull()
                val item = numero?.let { itens.getOrNull(it - 1) }
                if (item == null) {
                    println("Número inválido.")
                    continue
                }
                carrinho.removerProduto(item.first)
                println("${item.first.nome} removido do carrinho.")
            }

            "7" -> carrinho.exibirCarrinho()

            "8" -> loja.finalizarCompra(cliente, carrinho)

            "0" -> {
                println("Saindo...")
                return
            }

            else -> println("Opção inválida.")
        }
    }
}
