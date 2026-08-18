data class Produto(
    val id: Int,
    val nome: String,
    val preco: Double,
    var estoque: Int
) {
    fun exibirDetalhes() {
        println("Produto(id=$id, nome=$nome, preco=R$ $preco, estoque=$estoque)")
    }
}