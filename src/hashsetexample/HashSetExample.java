/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hashsetexample;
import java.util.HashSet;
/**
 *
 * @author anzoh
 */
public class HashSetExample {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // Create a HasSet
        HashSet<String> fruits = new HashSet<>();
        //Add items!
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("orange");
        fruits.add("apple");
        //Print the set!
        System.out.println("fruits in the set: " + fruits);
        
        //check if items exist!
        if(fruits.contains("banana")){
            System.out.println("Set contains banana!");
        }
        
        fruits.remove("orange");
        System.out.println("After removing orange: " + fruits);
        
        System.out.println("All fruits:");
        for(String fruit : fruits){
            System.out.println(fruit);
        }
        
    }
    
}
