/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;

/**
 *
 * @author reroes
 */
public class Ejemplo012 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String informe5 =  "Ciclo con incremente de contador de 5";
        String informe3 = "Ciclo con incremente de contador de 3 en 3";
        int suma1= 0;
        int suma2 = 0;
      
        for (int i = 0; i < 10; i += 5) {
            informe5 = String.format("%s\n%d",informe5,i);
            suma1 = suma1 + i;
        }
                
        
        for (int i = 0; i < 10; i += 3) {
            informe3 = String.format("%s\n%d",informe3,i);
            suma2 = suma2 + i;
            
        }
        
        
        System.out.printf("%s\nLa suma es igual a: %d\n%s\nLa suma es igual a: %d\n",
                informe5,suma1, 
                informe3, suma2);
    }
    
}
