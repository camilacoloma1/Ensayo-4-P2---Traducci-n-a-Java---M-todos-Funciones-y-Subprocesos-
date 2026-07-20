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
public class ejercicio11 {
    public static boolean esPar(int numero) {

        return numero % 2 == 0;

    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = teclado.nextInt();

        if (esPar(numero)) {
            System.out.println("El número es par.");
        } else {
            System.out.println("El número es impar.");
        }

    }

}
