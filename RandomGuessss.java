/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package randomguess;
import javax.swing.JOptionPane;

/**
 *
 * @author masha
 */
public class RandomGuess {

    
    public static void main(String[] args) {
 
        JOptionPane.showMessageDialog(null, "Think of a number between 1 and 10.");
        int randomNumber = 1 + (int)(Math.random() * 10);
        JOptionPane.showMessageDialog(null, "The random number is: " + randomNumber);
    }
    
}
