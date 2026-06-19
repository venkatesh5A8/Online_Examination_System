import java.util.Scanner;

// interface
interface Exam{
    void conductExam();
    void displayResult();
}

// Implementation class
class OnlineExam implements Exam{

    private String studentName;
    private int score=0;

    String[] quations={
        "1.Java is a?",
        "2.Which keyword is used for inheritance?",
        "3.JVM stands for?",
        "4.Which collection stores unique values?",
        "5.Interface methods are by default?"
    };

    String[][] options={
        {"1.Programming Language","2.Database","3.Operating Systems","4.Browser"},
        {"1.implements","2.Extend","3.inherits","4.super"},
        {"1.Java Virtuval Machine","2.Java Variable Method","3.Joint Virtual Machine","4.None"},
        {"1.ArrayList","2.LinkedList","3.HashSet","4.Vector"},
        {"1.private","2.protected","3.public abstract","4.static"}
    };

    int[] answers={1,2,1,3,3};

    Scanner s=new Scanner(System.in);

    public OnlineExam(String studentName){
        this.studentName=studentName;
    }

    @Override
    public void conductExam(){
        System.out.println("\n ===== Online Exam Started =====");
        for(int i=0; i<quations.length; i++){
            System.out.println("\n"+quations[i]);

            for(String option:options[i]){
                System.out.println(option);
            }
            System.out.println("Enter Your Answer:");
            int userAnswer=s.nextInt();

            if(userAnswer==answers[i]){
                score ++;
            }
        }
    }

    @Override
    public void displayResult(){
        System.out.println("\n ===== Result =====");
        System.out.println("Student Name:"+studentName);
        System.out.println("Score:"+score+"/"+quations.length);

        double percentage=(score * 100.0)/quations.length;

        System.out.println("Percentage:"+percentage+"%");

        if(percentage >= 80){
            System.out.println("Grade : A");
        }
        else if(percentage >= 60){
            System.out.println("Grade : B");
        }
        else if(percentage >= 40){
            System.out.println("Grade : C");
        }
        else{
            System.out.println("Grade : Fail");
        }
    }
}

// main class
public class OnlineExaminationSystem{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);

        System.out.println("\n ===== Online Examination System =====");

        System.out.print("Enter Student Name:");
        String name=s.nextLine();

        Exam exam=new OnlineExam(name);

        exam.conductExam();
        exam.displayResult();

        s.close();
    }
}