/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

/**
 *
 * @author JOÃOHENIQUEALMEIDACA
 */
public class Abelha extends Inseto {
     private boolean ferroa;
    
    public Abelha (String especie, int qntPatas, boolean peconhento) {
    super(especie, qntPatas, peconhento);
    this.ferroa = ferroa;
}
    
  @Override
  public void serInvertebrado(){
      System.out.println("A abelha não é vertebrada!");    
  }
  
  public void comerFolha(){
      System.out.println("A abelha não come folhas!");
  }
  
    public void buscarAcucar(){
        System.out.println(super.getEspecie() + "não gosta de açúcar");
    }
    
    public boolean Getpeconhento(){
        return false;
    }
    
   public boolean getFerroa(){
       return this.ferroa;
   }
}
