/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

/**
 *
 * @author JOÃOHENIQUEALMEIDACA
 */
public class Formiga extends Inseto {
    private boolean ferroa;
    
    public Formiga (String especie, int qntPatas, boolean peconhento) {
    super(especie, qntPatas, peconhento);
    this.ferroa = ferroa;
}
    
  @Override
  public void serInvertebrado(){
      System.out.println("A formiga não é vertebrada!");    
  }
  
  public void comerFolha(){
      System.out.println("A formiga está comendo folhas agora!");
  }
  
    public void buscarAcucar(){
        System.out.println(super.getEspecie() + "está buscando açúcar na sua cozinha!");
    }
    
    public boolean Getpeconhento(){
        return false;
    }
}
