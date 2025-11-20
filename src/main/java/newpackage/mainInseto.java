/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.util.Scanner;

/**
 *
 * @author JOÃOHENIQUEALMEIDACA
 */
public class mainInseto {
    public static void main(String[] args) {
   
        Abelha abelha = new Abelha ("Apis mellifera", 6, false);
       
        Scanner abl = new Scanner (System.in);
        System.out.println("Digite aqui o nome do inseto que você deseja conhecer:");
        String inseto = abl.nextLine();
        
        
        
        
        
        
        
        //System.out.println("--- Detalhes do Inseto ---");
      
        //System.out.println("Espécie" + abelha.getEspecie()); 
       //System.out.println("Idade" + abelha.getQntPatas()); 
     
        //System.out.println("Raça" + abelha.getPeconhento()); 
        //System.out.println("\n --- Comportamentos ---");
       
        //abelha.getFerroa();
        
        
    }
  
}

