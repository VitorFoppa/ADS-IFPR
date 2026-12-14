class Compromisso{
    String nome;

    Horario hora = new Horario();
    Data data = new Data();

    void print(){
        System.out.println(nome);
        hora.print();
        data.print();
    }
}

class Horario{
    int hora;
    int minuto;
    int segundo;

    void print(){
        System.out.println(hora);
        System.out.println(minuto);
        System.out.println(segundo);
    }

}

class Data{
    int dia;
    int mes;
    int ano;

    void print(){
        System.out.println(dia);
        System.out.println(mes);
        System.out.println(ano);
    }

}

public class Compromisso2 {
    public static void main(String[] args){
        Compromisso compromisso = new Compromisso();

        compromisso.nome = "louça";
        compromisso.hora.hora = 1;
        compromisso.hora.minuto = 2;
        compromisso.hora.segundo = 3;
        compromisso.data.dia = 4;
        compromisso.data.mes = 5;
        compromisso.data.ano = 6;

        compromisso.print();
    }
}
