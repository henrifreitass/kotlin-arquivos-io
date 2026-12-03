import java.io.File
fun main() {
    val arquivo = File("funcionarios.txt")
    arquivo.writeText("Ana;3500.0\nCarlos;2800.0\nMariana;4200.0\nPedro;3000.0")
    val linhas = arquivo.readLines()
    var somaSalarios = 0.0
    for (linha in linhas) somaSalarios += linha.split(";")[1].toDouble()
    val media = somaSalarios / linhas.size
    println("Média salarial: R$ $media")
    for (linha in linhas) {
        val dados = linha.split(";")
        if (dados[1].toDouble() > media) println(dados[0])
    }
}
