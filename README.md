# 💾 Leitura e Escrita de Arquivos (I/O) em Kotlin

## 🧠 Conceitos Abordados

* **Persistência de Dados e Classe `File`:** Diferença entre memória volátil (RAM) e armazenamento em disco, uso de `java.io.File`, caminhos relativos/absolutos e verificação com `.exists()`.
* **Escrita de Arquivos:** Sobrescrita com `.writeText()` e acréscimo contínuo sem perda de dados com `.appendText()`.
* **Leitura de Arquivos:** Leitura integral com `.readText()`, leitura por linhas com `.readLines()` e leitura em fluxo linha a linha com `.forEachLine {}`.
* **Processamento de Dados e Controle de Fluxo:** Parsing com `.split()`, conversão de tipos, integração com arrays/matrizes, ordenação e controle de laços com `continue` e `break` (incluindo sinalizadores para laços aninhados).

---

## 📂 Estrutura do Repositório

Os exercícios estão organizados por nível de dificuldade:

### Nível Iniciante
| Arquivo | Exercício | Descrição |
| :--- | :--- | :--- |
| `DiarioDigital.kt` | **1. Diário Digital Simples** | Lê uma frase via `readln()`, grava em `diario.txt` e exibe o conteúdo salvo no console. |
| `RegistroLogs.kt` | **2. Registro Contínuo de Logs** | Percorre um array com 4 eventos do sistema e anexa cada um em uma nova linha de `sistema.log` sem sobrescrever registros anteriores. |
| `ContadorLinhasCaracteres.kt` | **3. Contador de Linhas e Caracteres** | Verifica se `poema.txt` existe e exibe o total de linhas e a soma total de caracteres do texto. |

### Nível Intermediário
| Arquivo | Exercício | Descrição |
| :--- | :--- | :--- |
| `FiltroNumerosPares.kt` | **4. Filtro de Números Pares** | Gera `numeros.txt` de `1` a `50`, lê o arquivo e grava apenas os números pares em `pares.txt`. |
| `FolhaPagamento.kt` | **5. Processador de Folha de Pagamento (CSV)** | Lê `funcionarios.txt` (`Nome; Salario`), calcula a média salarial e exibe os funcionários acima da média. |
| `ValidadorSenhas.kt` | **6. Validador de Senhas** | Lê `senhas.txt` com `forEachLine`, ignora senhas com menos de 6 caracteres usando `continue` e salva as válidas em `senhas_aprovadas.txt`. |
| `MesclagemArquivos.kt` | **7. Mesclagem de Arquivos** | Lê `turma_a.txt` e `turma_b.txt` e gera `lista_geral.txt` com todos os nomes ordenados alfabeticamente. |

### Nível Avançado
| Arquivo | Exercício | Descrição |
| :--- | :--- | :--- |
| `BoletimEscolarPersistente.kt` | **8. Boletim Escolar Persistente** | Calcula médias de 4 alunos a partir de uma matriz `4x3` e um array de nomes, gravando o resultado em `boletim_final.txt`. |
| `AuditoriaEstoque.kt` | **9. Auditoria de Estoque Crítico** | Carrega `estoque_galpao.txt` em uma matriz `3x4`, ignora corredores bloqueados (`-1`) com `continue` e interrompe a auditoria com `break` ao encontrar ruptura (`0`). |
| `RankingJogo.kt` | **10. Sistema de Ranking de Jogo** | Lê `ranking.txt`, adiciona um novo jogador e pontuação via teclado, reordena do maior para o menor e atualiza o arquivo mantendo o Top 5. |
