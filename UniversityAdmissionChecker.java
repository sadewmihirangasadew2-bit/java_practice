/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package university.admission.checker;
import java.util.Scanner;
public class UniversityAdmissionChecker {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter your Age:");
        int age = input.nextInt();
        
        System.out.print("Enter your marks:");
        int marks = input.nextInt();
        
        System.out.println("Do you have a english qualification true/false:");
        boolean english = input.nextBoolean();
        
        boolean eligible = age >= 18 && marks >= 50 && english;
        
        System.out.println("your result is :"+eligible);
        
    }
    
}
