import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("=== STUDENT GRADE CALCULATOR ===");
        System.out.print("Enter number of subjects: ");
        int numSubjects = sc.nextInt();
        
        int totalMarks = 0;
        
        // Get marks for each subject
        for(int i = 1; i <= numSubjects; i++) {
            System.out.print("Enter marks for Subject " + i + " (out of 100): ");
            int marks = sc.nextInt();
            
            // Validate marks
            while(marks < 0 || marks > 100) {
                System.out.print("Invalid! Enter marks between 0-100: ");
                marks = sc.nextInt();
            }
            totalMarks += marks;
        }
        
        // Calculate average
        double average = (double) totalMarks / numSubjects;
        
        // Assign grade
        String grade;
        if(average >= 90) grade = "A+";
        else if(average >= 80) grade = "A";
        else if(average >= 70) grade = "B";
        else if(average >= 60) grade = "C";
        else if(average >= 50) grade = "D";
        else grade = "F - Fail";
        
        // Display results
        System.out.println("\n======= RESULT =======");
        System.out.println("Total Marks: " + totalMarks + "/" + (numSubjects * 100));
        System.out.println("Average Percentage: " + String.format("%.2f", average) + "%");
        System.out.println("Grade: " + grade);
        System.out.println("======================");
        
        sc.close();
    }
}