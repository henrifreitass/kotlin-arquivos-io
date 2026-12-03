import java.io.File
fun main() {
    val arquivo = File("poema.txt")
    arquivo.writeText("O sol nasceu\nA manhã chegou\nO vento soprou\nA flor desabrochou\nE o dia começou")
    if (arquivo.exists()) {
        val linhas = arquivo.readLines()
        val caracteres = arquivo.readText().length
        println("Quantidade de linhas: ${linhas.size}")
        println("Total de caracteres: $caracteres")
    } else println("Arquivo não encontrado!")
}
