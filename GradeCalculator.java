import java.util.Scanner;
public class GradeCalculator{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char grade;
        System.out.println("Enter the student marks:");
        int marks=sc.nextInt();
        if(marks>90){
            grade='A';
        }
        else if(marks>=75 && marks<90){
            grade='B';
        }
        else if(marks>=50 && marks<75){
            grade='C';
        }
        else{
            grade='F';
        }
        System.out.println("The grade of student is:"+  grade);
        
        
        
    }
}
    

