/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

/**
 *
 * @author JOÃOHENIQUEALMEIDACA
 */
public class Inseto {
     // 1. Atributos da superclasse
    private String especie;
    private int qntPatas;
    private boolean peconhento;
    
    // 2. Construtor da superclasse
    public Inseto (String especie, int qntPatas, boolean peconhento){
        this.especie = especie;
        this.qntPatas = qntPatas;
        this.peconhento = peconhento;
    }
    
    // 3. Método comum
    public void serInvertebrado() {
        System.out.println("O animal em questão é invertebrado!");
    }
    
    // 4. Getters para acessar atributos privados (encapsulamento)
    public String getEspecie() {
        return especie;
    }
    
    public int getQntPatas() {
        return qntPatas;
        
    }
    
    public boolean getPeconhento() {
        return peconhento;
    }
    
    
}
