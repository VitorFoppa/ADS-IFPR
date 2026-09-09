class Pessoa{
    String nome;
    int idade;
    Endereco end = new Endereco();

    void print(){
        System.out.println(nome);
        System.out.println(idade);
        end.print();
    }
}

class Endereco{
    String rua;
    int numero;
    String cidade;
    String cep;
    String estado;

    void print(){
        System.out.println(rua);
        System.out.println(numero);
        System.out.println(cidade);
        System.out.println(cep);
        System.out.println(estado);
    }

}

public class Registros {

    public static void main(String[] args) {
        Pessoa aluno;
        aluno = new Pessoa();

        aluno.nome = "Vitor";
        aluno.idade = 26;
        aluno.end.rua = "algum lugar";
        aluno.end.numero = 15;
        aluno.end.cidade = "Sto";
        aluno.end.cep = "90.987-00";
        aluno.end.estado = "Parana";


        aluno.print();

        System.out.println("=====================");

        System.out.println(aluno.nome);
        System.out.println(aluno.idade);

        Pessoa[] alunos = new Pessoa[10];

        for(int i=0; i<alunos.length; i++){
            alunos[i] = new Pessoa();
        }
    }
    
}
