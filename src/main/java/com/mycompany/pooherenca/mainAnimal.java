/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pooherenca;

/**
 *
 * @author JOÃOHENIQUEALMEIDACA
 */
public class mainAnimal {
    public static void main(String[] args) {
        // Criando um objeto da superclasse Cachorro
        Cachorro meuCachorro = new Cachorro ("Rex", 3, "Pastor Alemão");
        System.out.println("--- Detalhes do Objeto ---");
        // Acessa atributos herdados através dos Getters
        System.out.println("Nome" + meuCachorro.getNome()); //Herdado de Animal
        System.out.println("Idade" + meuCachorro.getIdade()); //Herdade de Animal
        // Acessa atributos específicos 
        System.out.println("Raça" + meuCachorro.getRaca()); //Específico de Cachorro
        System.out.println("\n --- Comportamentos ---");
        // Executa o método de latido
        meuCachorro.emitirSom();
        meuCachorro.abanarRabo();
    }
  
}
