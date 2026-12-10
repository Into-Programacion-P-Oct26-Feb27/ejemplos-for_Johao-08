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
public class Ejemplo001 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String cadenaFinal = "";
        for (int i = 11; i <= 10; i++) {
            
            cadenaFinal = String.format("%s%d\n", 
                    cadenaFinal,i);
        }/*
        No se ingresa al primer for ya que al momento de cambiar el valor de i a 10 
        no cumple con la condiocion de i<=10
        */
        
        for (int i = 1; i < 11; i++) {
            cadenaFinal = String.format("%s%d\n", 
                    cadenaFinal,i);
        }
        
        System.out.printf("%s", cadenaFinal);

    }

}
