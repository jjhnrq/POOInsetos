/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pooherenca;

/**
 *
 * @author JOÃOHENIQUEALMEIDACA
 */
public class Animal {
       // 1. Atributos da superclasse
    private String nome;
    private int idade;
    
    // 2. Construtor da superclasse
    public Animal (String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }
    
    // 3. Método comum
    public void emitirSom() {
        System.out.println("O animal faz um som!");
    }
    
    // 4. Getters para acessar atributos privados (encapsulamento)
    public String getNome() {
        return nome;
    }
    
    public int getIdade() {
        return idade;
    }
    
    
}
