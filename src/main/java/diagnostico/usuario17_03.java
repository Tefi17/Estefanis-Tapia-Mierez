/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diagnostico;
import java.util.Scanner;
/**
 *
 * @author Usuario
 */
public class usuario17_03 {  
    public static void main(String[] args) {
        Scanner teclado = new Scanner (System.in);
        System.out.println("ingresa tu nombre");
        String nombre= teclado.nextLine();
        
        Scanner num = new Scanner (System.in);
        System.out.println("ingresa tu edad");
        int edad = num.nextInt();
        
        Scanner salario = new Scanner (System.in);
        System.out.println("ingresa tu salario");
        int monto=salario.nextInt();
        
        System.out.println("tu nombre es "+nombre);
        System.out.println("tu edad es "+edad);
        System.out.println("y su salarios es de "+ monto);
        
        
        
        
        
    }
}
