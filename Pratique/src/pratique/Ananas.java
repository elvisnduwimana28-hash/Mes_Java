/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO;

/**
 *
 * @author Etudiant
 */
public class Ananas extends Fruit implements PeelFruit{
	private boolean peeled=false;

    public Ananas() {
        super("Pineaple");
    }

    @Override
    public void taste() {
        System.out.println("L'ananas a un gout un peu acide");
        
    }

    @Override
    public int getSize() {
        return 2;
    }

    @Override
    public boolean hasSeed() {
        return false;
    
    }
    
    @Override
    public boolean isPeeled() {
    	return peeled;
    }
    
    @Override
    
    public String getSkinType() {
    	return "Piquante";
    }
    
   
    
}
