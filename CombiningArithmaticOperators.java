/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package combining.arithmatic.operators;

public class CombiningArithmaticOperators {

    
    public static void main(String[] args) {
        
        int item1 = 1500;
        int item2 = 2500;
        int item3 = 1000;
        int payment = 6000;
        
        int total = (item1 + item2 + item3);
        int remain = (payment - total);
        double aver = total/3.0;
        
        System.out.println("total:"+total);
        System.out.println("remaining:"+remain);
        System.out.println("average:"+aver);
    }
    
}
