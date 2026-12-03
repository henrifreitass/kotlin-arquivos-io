import java.io.File
fun main() {
    val arquivoSenhas = File("senhas.txt")
    val arquivoAprovadas = File("senhas_aprovadas.txt")
    arquivoSenhas.writeText("abc\nsenha123\nkotlin2026\n12345\nprogramacao\nabc123")
    arquivoAprovadas.writeText("")
    arquivoSenhas.forEachLine { senha ->
        if (senha.length >= 6) arquivoAprovadas.appendText("$senha\n")
    }
    println("Senhas válidas salvas com sucesso!")
}
