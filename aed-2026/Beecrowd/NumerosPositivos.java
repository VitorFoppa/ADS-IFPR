import java.io.IOException;
import java.util.Scanner;
 
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class NumerosPositivos {
    
    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String mensagem){
        double valor;
        System.out.print(mensagem);
        valor = entrada.nextDouble();
        return valor;
    }

 
    public static void main(String[] args) throws IOException {
 
        int acumulador = 0;
        int numeros = 0;
    
        do{
            
            double teste = 0;
            teste = lerInteiro("");

            if(teste > 0){
                acumulador = acumulador + 1;
            }
            
            numeros++;

        }while(numeros < 6);

        System.out.println(acumulador + " valores positivos");
 
    }
 
}