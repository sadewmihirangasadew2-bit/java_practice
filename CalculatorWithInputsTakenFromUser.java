/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculator.with.inputs.taken.from.user;
import java.util.Scanner;
public class CalculatorWithInputsTakenFromUser {

    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
         System.out.print("Enter your first number:");
         double num1 = input.nextDouble();
         
         System.out.print("Enter your second number:");
         double num2 = input.nextDouble();
         
         
         double add = num1 + num2;
         double sub = num1 - num2;
         double mul = num1 * num2;
         double div = num1 / num2;
         double mod = num1 % num2;
         
         System.out.println("-------- Calculator results ---------");
         System.out.println("Addition: "+add);
         System.out.println("Subtraction: "+sub);
         System.out.println("Multiplication: "+mul);
         System.out.println("Division: "+div);
         System.out.println("Modulus: "+mod);
         
    }
    
}
