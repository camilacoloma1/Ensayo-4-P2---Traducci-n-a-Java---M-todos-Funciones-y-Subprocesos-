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
public class ejercicio9 {
    public static double calcularPromedio(double n1, double n2, double n3) {

        return (n1 + n2 + n3) / 3;

    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Nota 1: ");
        double n1 = teclado.nextDouble();

        System.out.print("Nota 2: ");
        double n2 = teclado.nextDouble();

        System.out.print("Nota 3: ");
        double n3 = teclado.nextDouble();

        double promedio = calcularPromedio(n1, n2, n3);

        System.out.println("Promedio: " + promedio);

        if (promedio >= 7) {
            System.out.println("Aprobó");
        } else {
            System.out.println("Reprobó");
        }

    }

}
