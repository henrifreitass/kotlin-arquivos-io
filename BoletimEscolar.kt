import java.io.File
fun main() {
    val nomes = arrayOf("Ana", "Carlos", "Mariana", "Pedro")
    val notas = arrayOf(
        doubleArrayOf(8.0, 7.5, 9.0),
        doubleArrayOf(6.0, 5.5, 7.0),
        doubleArrayOf(9.0, 8.5, 10.0),
        doubleArrayOf(5.0, 6.0, 4.5)
    )
    val arquivo = File("boletim_final.txt")
    arquivo.writeText("")
    for (i in notas.indices) {
        val media = notas[i].average()
        val situacao = if (media >= 7.0) "Aprovado" else "Reprovado"
        arquivo.appendText("Aluno: ${nomes[i]} | Média: $media | Situação: $situacao\n")
    }
    println(arquivo.readText())
}
