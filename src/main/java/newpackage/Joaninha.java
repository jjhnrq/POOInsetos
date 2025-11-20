/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

/**
 *
 * @author JOÃOHENIQUEALMEIDACA
 */
public class Joaninha extends Inseto {
    private boolean voa;
    
    public Joaninha (String especie, int qntPatas, boolean peconhento) {
    super(especie, qntPatas, peconhento);
    this.voa = voa;
}
    
  @Override
  public void serInvertebrado(){
      System.out.println("A Joaninha não é vertebrada!");    
  }
  
  public void comerFolha(){
      System.out.println("A Joaninha está comendo folhas agora!");
  }
  
    public void buscarAcucar(){
        System.out.println(super.getEspecie() + "não gosta de açúcar");
    }
    
    public boolean Getpeconhento(){
        return false;
    }
}

