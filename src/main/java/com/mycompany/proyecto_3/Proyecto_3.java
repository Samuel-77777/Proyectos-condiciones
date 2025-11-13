/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyecto_3;

import java.util.Scanner;

/**
 *
 * @author B17-10207-017
 */
public class Proyecto_3 {

    public static void main(String[] args) {
             int opcion;
        System.out.print("Elegir estado civil: ");
        
        System.out.println("Estado civil 1: casado 2: Separado 3: viudo 4: Divorciado 5: otro ");
        
        Scanner capturaestado = new Scanner(System.in);
        opcion = capturaestado.nextInt();
        
       String estadocivil = "";
       
       switch(opcion){
           case 0:
              estadocivil = "valor no especificado";
            break;
            
            case 1:
               estadocivil = "casado";
            break;
            
            case 2:
               estadocivil = "separado";
               
            case 3:
               estadocivil = "viudo";
            break;
            
            case 4:
               estadocivil = "divorciado";
            break;
            
            case 5:
               estadocivil = "otro";
            break;
            
            default:
                    estadocivil = "elija una opcion que este entre"; 
                    
                
            
       }
       
       System.out.println("el estado civil de la persona es " + estadocivil);  

 
       
       
     int suma = 0;
     int i = 0;
     while  (suma<5){
       }
        
         i++;
         suma=suma+i;
             
        System.out.println("la suma de i=1."+i+ " es "+suma);
    }
}
