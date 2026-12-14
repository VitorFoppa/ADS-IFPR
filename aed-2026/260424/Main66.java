import java.util.Scanner;

public class Main66 {
    
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }
    public static void main(String[] args) {
        int valor;
        int centena, dezena, unidade;

        valor = lerInteiro("Valor: ");

        centena = valor / 100;
        dezena = (valor % 100) / 10;
        unidade = valor % 10;

        switch(centena){
            case 1 -> {
                if(valor == 100){
                    System.out.print("Cem");
                }else{
                    System.out.print("Cento");
                }
            }
            case 2 -> System.out.print("Duzentos");
            case 3 -> System.out.print("Trezentos");
            case 4 -> System.out.print("Quatrocentos");
            case 5 -> System.out.print("Quinhentos");
            case 6 -> System.out.print("Seiscentos");
            case 7 -> System.out.print("Setecentos");
            case 8 -> System.out.print("Oitocentos");
            case 9 -> System.out.print("Novecentos");
        }
        if(dezena != 0){
            System.out.print(" e ");
        }

        switch(dezena){
            case 1:
                switch(unidade){
                    case 1 -> System.out.print("Onze");
                    case 2 -> System.out.print("Doze");
                    case 3 -> System.out.print("Trez");
                    case 4 -> System.out.print("Quatorze");
                    case 5 -> System.out.print("Quinze");
                    case 6 -> System.out.print("Dezesseis");
                    case 7 -> System.out.print("Dezessete");
                    case 8 -> System.out.print("Dezoito");
                    case 9 -> System.out.print("Dezenove");
        }


            case 2:
                System.out.print("Vinte");
                break;
            case 3:
                System.out.print("Trinta");
                break;
            case 4:
                System.out.print("Quarenta");
                break;
            case 5:
                System.out.print("Cinquenta");
                break;
            case 6:
                System.out.print("Sessenta");
                break;
            case 7:
                System.out.print("Setenta");
                break;
            case 8:
                System.out.print("Oitenta");
                break;
            case 9:
                System.out.print("Noventa");
                break;
        }

        if(unidade != 0 && dezena !=1){
            System.out.print(" e ");
        }

        switch(unidade){
            case 1 -> System.out.print("Um");
            case 2 -> System.out.print("Dois");
            case 3 -> System.out.print("Tres");
            case 4 -> System.out.print("Quatro");
            case 5 -> System.out.print("Cinco");
            case 6 -> System.out.print("Seis");
            case 7 -> System.out.print("Sete");
            case 8 -> System.out.print("Oito");
            case 9 -> System.out.print("Nove");
        }

        if(valor == 0){
            System.out.print("Zero");
        }

        System.out.println();

    }
}
