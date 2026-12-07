"""01 - Estrutura de um programa: "Olá, mundo", ponto de entrada e comentários.

Em Python não existe classe nem método main obrigatório: o arquivo é
executado de cima para baixo, linha por linha.

Este texto entre três aspas é uma docstring: documenta o arquivo (ou uma
função) e faz o papel do Javadoc.

Como executar:  python3 01-ola_mundo.py
"""

# Comentário de uma linha: começa com # e vai até o fim da linha.
# Python não tem comentário de várias linhas como o /* ... */ do Java:
# usa-se um # em cada linha.

print("Olá, mundo!")    # o programa mínimo é só esta linha


def main():
    """Ponto de entrada por convenção. Não é obrigatório, mas organiza o código."""
    print("Executando a função main()")


# __name__ vale "__main__" quando o arquivo é executado diretamente e vale o
# nome do módulo quando o arquivo é importado por outro. Assim, main() só
# roda na execução direta.
if __name__ == "__main__":
    main()


# Saída:
# Olá, mundo!
# Executando a função main()
#
# Equivalente em Java:
# public class OlaMundo {
#     public static void main(String[] args) {   // ponto de entrada obrigatório
#         System.out.println("Olá, mundo!");     // comentário de uma linha
#     }
# }
