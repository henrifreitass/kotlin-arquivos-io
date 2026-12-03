import java.io.File
fun main() {
    val turmaA = File("turma_a.txt")
    val turmaB = File("turma_b.txt")
    val listaGeral = File("lista_geral.txt")
    turmaA.writeText("Ana\nCarlos\nBeatriz\nDaniel")
    turmaB.writeText("Eduardo\nFernanda\nGabriel\nHelena")
    val alunosOrdenados = (turmaA.readLines() + turmaB.readLines()).sorted()
    listaGeral.writeText(alunosOrdenados.joinToString("\n"))
    println(listaGeral.readText())
}
