
def exibir_menu():
    while True:
        print("\n================================")
        print("       DEMONSTRAÇÃO PYTHON")
        print("================================")
        print("1 - Cadastro de alunos")
        print("2 - Média de um vetor")
        print("3 - Multiplicação de matrizes")
        print("0 - Sair")
        print("================================")

        opcao = input("Escolha uma opção: ")

        if opcao == "1":
            executar("cadastro_alunos.py")

        elif opcao == "2":
            executar("media_vetor.py")

        elif opcao == "3":
            executar("multiplicacao_matrizes.py")

        elif opcao == "0":
            print("Encerrando demonstração...")
            break

        else:
            print("Opção inválida!")


def executar(arquivo):
    import subprocess
    import os

    caminho = os.path.join(
        os.path.dirname(__file__),
        arquivo
    )

    subprocess.run(["python", caminho])


if __name__ == "__main__":
    exibir_menu()
