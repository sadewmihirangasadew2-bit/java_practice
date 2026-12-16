/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package student.information.program;
import java.util.Scanner;
public class StudentInformationProgram {

    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       
        System.out.print("Enter your name:");
        String name = input.nextLine();
        
        System.out.print("Enter your Age:");
        int age = input.nextInt();
        input.nextLine();
        
        System.out.print("Enter your university:");
        String university = input.nextLine();
        
        System.out.print("Enter your Course:");
        String Course = input.nextLine();
        
        System.out.print("Enter your GPA:");
        double GPA = input.nextDouble();
        
        
        System.out.println("----------- Student Information ---------");
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("university: "+university);
        System.out.println("course: "+Course);
        System.out.println("GPA: "+GPA);
    }
    
}
