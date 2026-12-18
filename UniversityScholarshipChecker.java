/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package university.scholarship.checker;
import java.util.Scanner;
public class UniversityScholarshipChecker {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the students age:");
        int age = input.nextInt();
        
        System.out.print("Enter the marks for Mathematics:");
        int mark1 = input.nextInt();
        
        System.out.print("Enter the marks for computing:");
        int mark2 = input.nextInt();
        
        System.out.print("do you have a english qualification? (true/false)");
        boolean english = input.nextBoolean();
        
        boolean ageEligible  = age >= 18;
        boolean marksEligible = mark1 >= 80 || mark2 >=80;
        boolean englishEligible = english;
        boolean scholarship = ageEligible && marksEligible && englishEligible;
        
        System.out.println("------ SCHOLARSHIP RESULTS -------");
        System.out.println("Age eligible: "+ageEligible);
        System.out.println("marks eligible: "+marksEligible);
        System.out.println("English eligible: "+englishEligible);
        System.out.println("Scholarship eligible: "+scholarship);
    }
    
}
