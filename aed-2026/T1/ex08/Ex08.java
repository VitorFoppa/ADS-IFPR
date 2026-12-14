import java.util.Scanner;

public class Ex08 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem){
        int valor;
        System.out.print(mensagem);
        valor = entrada.nextInt();
        return valor;
    }

    public static double lerDouble(String mensagem){
        double numero;
        System.out.print(mensagem);
        numero = entrada.nextDouble();
        return numero;
    }
    
    public static void main(String[] args) {
        int lados;
        double medida;
        double area;

        lados = lerInteiro("Digite o numero de lados: ");
        medida = lerDouble("Digite o lado em cm: ");


        if(lados < 3){
            System.out.println("Não é um poligono");
        }else if(lados == 3){
            area = (Math.pow(medida, 2) * Math.sqrt(3)) / 4;
            System.out.println("Triangulo");
            System.out.println(area);
        }else if(lados == 4){
            area = medida*medida;
            System.out.println("Quadrado");
            System.out.println(area);
        }else if(lados == 5){ 
            System.out.println("Pentagono");
        }else{
            System.out.println("Poligono não identificado");
        }

        entrada.close();
    }
}
