/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ensayo4p2traducciónajavamétodos.funcionesysubprocesos;
import java.util.Random;
/**
 *
 * @author Camila Coloma
 */
public class ejercicio6 {
    public static int obtenerNumero() {
        Random aleatorio = new Random();
        return aleatorio.nextInt(100) + 1;
    }

    public static void main(String[] args) {

        int numero = obtenerNumero();

        System.out.println("Número aleatorio: " + numero);

    }

}
