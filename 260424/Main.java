import java.util.Scanner;

public class Main {
    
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
            case 1:
                if(valor == 100){
                    System.out.print("Cem");
                }else{
                    System.out.print("Cento");
                }
                break;
            case 2:
                System.out.print("Duzentos");
                break;
            case 3:
                System.out.print("Trezentos");
                break;
            case 4:
                System.out.print("Quatrocentos");
                break;
            case 5:
                System.out.print("Quinhentos");
                break;
            case 6:
                System.out.print("Seiscentos");
                break;
            case 7:
                System.out.print("Setecentos");
                break;
            case 8:
                System.out.print("Oitocentos");
                break;
            case 9:
                System.out.print("Novecentos");
                break;
        }
        if(dezena != 0){
            System.out.print(" e ");
        }

        switch(dezena){
            case 1:
                switch(unidade){
                    case 1:
                        System.out.print("Onze");
                        break;
                    case 2:
                        System.out.print("Doze");
                        break;
                    case 3:
                        System.out.print("Trez");
                        break;
                    case 4:
                        System.out.print("Quatorze");
                        break;
                    case 5:
                        System.out.print("Quinze");
                        break;
                    case 6:
                        System.out.print("Dezesseis");
                        break;
                    case 7:
                        System.out.print("Dezessete");
                        break;
                    case 8:
                        System.out.print("Dezoito");
                        break;
                    case 9:
                        System.out.print("Dezenove");
                        break;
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
            case 1:
                System.out.print("Um");
                break;
            case 2:
                System.out.print("Dois");
                break;
            case 3:
                System.out.print("Tres");
                break;
            case 4:
                System.out.print("Quatro");
                break;
            case 5:
                System.out.print("Cinco");
                break;
            case 6:
                System.out.print("Seis");
                break;
            case 7:
                System.out.print("Sete");
                break;
            case 8:
                System.out.print("Oito");
                break;
            case 9:
                System.out.print("Nove");
                break;
        }

        if(valor == 0){
            System.out.print("Zero");
        }

        System.out.println();

    }
}
