/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejemplo1_;

import java.util.Scanner;

/**
 *
 * @author PC
 */
public class Ejemplo1_ {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        // TODO code application logic here
               System.out.println("Digite el primer numero");
               int num1 = scanner.nextInt();
               System.out.println("Digite el segundo numero");
               int num2 = scanner.nextInt();
        int suma = 0;
        suma = Sumar (num1,num2);
        System.out.println("El resultado de la suma es:"+ suma);
        
        int resta = 0;
        resta = Restar(num1,num2);
        System.out.println("El resultado de la resta es:"+ resta);
        
        int multiplicación = 0;
        multiplicación = MultiplicaciónP (num1,num2);
        System.out.println("El resultado de la multiplicacion es:"+multiplicación);
    }
   public static int Sumar(int a, int b){
       int suma = a+b;
       return suma;
   }
       public static void SumarP(int a, int b){
           int suma = a+b;
           System.out.println("El resultado de la suma en el procedimiento es:"
                   +suma);
       }
       public static int Restar(int a, int b){
               int resta = a-b;
               return resta;
}
               public static void RestarP(int a, int b){
          int restar= a-b;
                   System.out.println("El resultado de la resta en el procedimiento es:"+restar);

       }
       public static int MultiplicaciónP(int a, int b){
       int multiplicación = a*b;
       return multiplicación;
       }
       public static void Multiplicación(int a, int b){
           int multiplicación = a*b;
           System.out.println("El resultado de la multiplicacion en el procedimiento es:"
                   +multiplicación);
       }
       
       }
       
       
   

