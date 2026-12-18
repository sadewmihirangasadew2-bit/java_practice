/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package student.grading.system;
import java.util.Scanner;
public class StudentGradingSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter your exam marks:");
        int marks = input.nextInt();
        
        
        if(marks < 0 || marks > 100){
            System.out.println("Invalid marks");
        }else if(marks >=75){
            System.out.println("Distinction");
        } else if(marks >= 65) {
            System.out.println("Credit");
        } else if (marks >= 50){
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
    
}
