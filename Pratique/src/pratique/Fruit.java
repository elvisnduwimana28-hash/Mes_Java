/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO;

/**
 *
 * @author Etudiant
 */
public abstract class Fruit {
    private String name;
    
    public Fruit(String name){
        this.name=name;
    }
    
    
    public abstract void taste();
    public abstract int getSize();
    public abstract boolean hasSeed();
    
    public void miam(){
        System.out.println("c'est bon ce " + getName());
    }
    public String getName(){
        return name;
    }
    
}
