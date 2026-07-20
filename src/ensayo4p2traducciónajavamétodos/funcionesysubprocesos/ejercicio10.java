/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ensayo4p2traducciónajavamétodos.funcionesysubprocesos;
import java.util.Scanner;
/**
 *
 * @author Camila Coloma
 */
public class ejercicio10 {
    public static int mayor(int a, int b) {

        if (a > b) {
            return a;
        } else {
            return b;
        }

    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Primer número: ");
        int a = teclado.nextInt();

        System.out.print("Segundo número: ");
        int b = teclado.nextInt();

        int resultado = mayor(a, b);

        System.out.println("El mayor es: " + resultado);

    }

}

