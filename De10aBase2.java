import java.util.Scanner;

public class De10aBase2
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa un número decimal");
        int decimal = sc.nextInt();

        int numero = decimal;
        String binario = "";

        while (numero > 0){
            int residuo = numero %2;
            binario = residuo + binario;
            numero = numero/2;
        }
        if (decimal == 0){
            binario = "0";
        }
        System.out.println("El número " + decimal + " en binario es: " + binario );
        sc.close();;
    }
}
