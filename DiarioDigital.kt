import java.io.File
fun main() {
    val arquivo = File("diario.txt")
    print("Escreva uma frase sobre seu dia: ")
    val frase = readln()
    arquivo.writeText(frase)
    println(arquivo.readText())
}
