/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package boundpropertiesobserver;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class BoundPropertiesObserver {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        LiveScoreBean lsb = new LiveScoreBean();
        Subscriber listener1 = new Subscriber();
        Subscriber listener2 = new Subscriber();
        lsb.addPropertyChangeListener(listener1);
        lsb.addPropertyChangeListener(listener2);
        
        
        
        boolean isInput = true;
        
        while (isInput) {
            System.out.print("Enter Score: ");
            String score = sc.nextLine();
            
            if (score.length() == 0) {
                isInput = false;
                System.out.println("END PROGRAM");
                continue;
            }
            
            lsb.setScoreLine(score);
        }
        
    }
    
}
