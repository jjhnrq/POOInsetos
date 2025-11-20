/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pooherenca;

/**
 *
 * @author JOÃOHENIQUEALMEIDACA
 */
public class Cachorro extends Animal {
    // Atributo específico da subclasse
    private String raca;
    // Construtor da subclasse
    public Cachorro(String nome, int idade, String raca) {
    // 1. Chamada obrigatória ao construtor da Superclasse
    // (NECESSÁRIA PARA INICIALIZAR 'NOME' E 'IDADE'
        super(nome, idade);
        
     // 2. Inicialização do atributo específico da Subclasse
         this.raca = raca;
    }
    
    // Método sobrescrito (Polimorfismo/Override)
    // O método 'emitirSom()' do Cachorro substitui do Animal
    @Override
    public void emitirSom() {
        System.out.println("O cachorro late: au au!");
    }
    
   // Método específico da subclasse 
    public void abanarRabo() {
        System.out.println(super.getNome() + "está abanando o rabo!");
    }

    public String getRaca() {
        return raca;
    }
    
}
