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
public class ejercicio8 {
    public static double calcularArea(double base, double altura) {

        return base * altura;

    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Base: ");
        double base = teclado.nextDouble();

        System.out.print("Altura: ");
        double altura = teclado.nextDouble();

        double area = calcularArea(base, altura);

        System.out.println("Área = " + area);

    }

}

