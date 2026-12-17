/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package marks.calculator;
import java.util.Scanner;
public class MarksCalculator {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter your name:");
        String name = input.nextLine();
        
        System.out.print("Enter university name:");
        String university = input.nextLine();
        
        System.out.print("Enter marks for 1 subject:");
        int sub1 = input.nextInt();
        
        System.out.print("Enter marks for 2 subject:");
        int sub2 = input.nextInt();
        
        System.out.print("Enter marks for 3 subject:");
        int sub3 = input.nextInt();
        
        int total = (sub1 + sub2 + sub3);
        double average = (total)/3.0;
        
        boolean greater = average >= 75;
        boolean second = average >= 50;
        boolean smaller = average < 50;
        
        System.out.println("------- STUDENT INFORMATION -------");
        System.out.println("Student name: "+name);
        System.out.println("University: "+university);
        System.out.println("Total marks: "+total);
        System.out.println("Average marks: "+average);
        System.out.println("Average >= 75: "+greater);
        System.out.println("Average >=50:"+second);
        System.out.println("Average < 50: "+smaller);
    }
    
}
