/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author alexis
 */import java.util.Scanner;
public class EJE3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println(" ingrese una nota del 0 al 10");
        int nota = sc.nextInt();

        if (nota >= 9 && nota <= 10) {
            System.out.println("Excelente");
        } else if (nota >= 7 && nota <= 8) {
            System.out.println("Aprobado");
        } else if (nota >= 4 && nota <= 6) {
            System.out.println("Recupera");
        } else if (nota >= 0 && nota <= 3) {
            System.out.println("Desaprobado");
        } else {
            System.out.println("Nota invalida");
    }
    
}
