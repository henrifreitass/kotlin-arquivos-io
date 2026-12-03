import java.io.File
fun main() {
    val arquivo = File("ranking.txt")
    arquivo.writeText("Jogador1;1500\nJogador2;1200\nJogador3;1800\nJogador4;900\nJogador5;1400")
    val jogadores = mutableListOf<Pair<String, Int>>()
    for (linha in arquivo.readLines()) {
        val dados = linha.split(";")
        jogadores.add(Pair(dados[0], dados[1].toInt()))
    }
    print("Digite o nome do novo jogador: ")
    val nome = readln()
    print("Digite a pontuação: ")
    val pontos = readln().toInt()
    jogadores.add(Pair(nome, pontos))
    val ranking = jogadores.sortedByDescending { it.second }.take(5)
    arquivo.writeText(ranking.joinToString("\n") { "${it.first};${it.second}" })
    println("=== TOP 5 ===")
    for ((indice, jogador) in ranking.withIndex()) {
        println("${indice + 1}. ${jogador.first} - ${jogador.second} pontos")
    }
}
