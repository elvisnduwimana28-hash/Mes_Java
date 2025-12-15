/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO;

/**
 *
 * @author Etudiant
 */
public class Apple extends Fruit{
    
    public Apple(){   
        super("Pomme");
    }

    @Override
    public void taste() {
        System.out.println("La pomme a un gout sucré");
    }

    @Override
    public int getSize() {
        return 1;
        
    }

    @Override
    public boolean hasSeed() {
        return true;
        
    }
    
}
