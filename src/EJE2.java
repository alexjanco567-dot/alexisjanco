/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author alexis
 */import java.util.Scanner;

public class EJE2 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("ingresa un num");
        int num = sc.nextInt();
        
      if (num >0){
          System.out.println("Número positivo");
        } else if (num < 0) {
            System.out.println("Número negativo");
        } else {
            System.out.println("Número neutro");
          
      }
        
    }
}
