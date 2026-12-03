import java.io.File
fun main() {
    val arquivo = File("estoque_galpao.txt")
    arquivo.writeText("10,-1,5,8\n4,7,-1,3\n6,2,0,9")
    val linhas = arquivo.readLines()
    val matriz = Array(3) { IntArray(4) }
    for (i in linhas.indices) {
        val valores = linhas[i].split(",")
        for (j in valores.indices) matriz[i][j] = valores[j].toInt()
    }
    var alertaEncontrado = false
    for (i in matriz.indices) {
        for (j in matriz[i].indices) {
            val quantidade = matriz[i][j]
            if (quantidade == -1) continue
            if (quantidade == 0) {
                println("ALERTA CRÍTICO: Ruptura de estoque na linha ${i + 1}, coluna ${j + 1}!")
                alertaEncontrado = true
                break
            }
        }
        if (alertaEncontrado) break
    }
}
