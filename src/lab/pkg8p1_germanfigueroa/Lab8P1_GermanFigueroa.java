/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab.pkg8p1_germanfigueroa;

import java.util.Scanner;

/**
 *
 * @author gafm2
 */
public class Lab8P1_GermanFigueroa {
     public static Scanner entrada = new Scanner(System.in);
    
    public static void main(String[] args) {
        int opcion = 0;
        
        System.out.println("JUEGO DE PIEDRA, PAPEL, O TIJERA");
        System.out.println("1. Piedra");
        System.out.println("2. Papel");
        System.out.println("3. Tijera");
        System.out.println("Ingrese una opcion: ");
        opcion = entrada.nextInt();
        System.out.println("Ingrese otra opcion: ");
        int opcion2 = entrada.nextInt();
        
        if(opcion == 1 && opcion2 == 2){
            System.out.println("Papel cubre piedra, perdio");
            
        }else if(opcion == 2 && opcion2 == 3){
            System.out.println("Tijera corta a papepl, perdio");
            
        }else if(opcion == 1 && opcion2 == 3){
            System.out.println("Piedra rompe a tijera, gana");
            
        }else if(opcion == 2 && opcion2 == 1){
            System.out.println("Papel cubre a piedra, gana");
            
        }else if(opcion == 3 && opcion2 == 2){
            System.out.println("Tijera corta a papel, gana");
            
        }else if(opcion == 1 && opcion2 == 1 || opcion == 2 && opcion2 == 2 || opcion == 3 && opcion2 == 3){
            System.out.println("Queda empatado");
            
        }else{
            System.out.println("Opcion invalida, tiene que ser 1, 2, o 3");
        }
        
    } 
}
    

