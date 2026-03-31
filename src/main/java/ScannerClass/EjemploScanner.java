/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ScannerClass;
import java.util.Scanner;
/**
 *
 * @author Usuario
 */
public class EjemploScanner {
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("escribe tu nombre");
        String nombre = teclado.nextLine();
        System.out.println("hola "+nombre);
        
        System.out.println("ingrese una letra");
        char letra = teclado.next().charAt(1);
        System.out.println("tu vocal es: "+letra );
        
        
        
        
        
        
        
        
    }
}
