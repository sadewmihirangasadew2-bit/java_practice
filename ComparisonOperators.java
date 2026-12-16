/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package comparison.operators;
import java.util.Scanner;
public class ComparisonOperators {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter your first number:");
        int num1 = input.nextInt();
        
        System.out.print("Enter your second number:");
        int num2 = input.nextInt();
        
        boolean greater = num1 >num2;
        boolean smaller = num1 < num2;
        boolean equal = num1 == num2;
        boolean different = num1 != num2;
        
        System.out.println(greater);
        System.out.println(smaller);
        System.out.println(equal);
        System.out.println(different);
        
    }
    
}
