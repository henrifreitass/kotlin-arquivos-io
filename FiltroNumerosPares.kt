import java.io.File
fun main() {
    val arquivoNumeros = File("numeros.txt")
    val arquivoPares = File("pares.txt")
    arquivoNumeros.writeText((1..50).joinToString("\n"))
    arquivoPares.writeText("")
    for (linha in arquivoNumeros.readLines()) {
        val numero = linha.toInt()
        if (numero % 2 == 0) arquivoPares.appendText("$numero\n")
    }
    println("Números pares salvos com sucesso!")
}
