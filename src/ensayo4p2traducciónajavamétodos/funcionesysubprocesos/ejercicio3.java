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
public class ejercicio3 {
    public static void saludar(String nombre) {

        System.out.println("Bienvenido " + nombre);

    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese su nombre: ");
        String nombre = teclado.nextLine();

        saludar(nombre);

    }

}
