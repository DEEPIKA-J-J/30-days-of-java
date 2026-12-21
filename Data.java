import java.util.Scanner;

public class Data {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("a:");
            int a = sc.nextInt();
            System.err.println("b:");
            int b = sc.nextInt();
            System.out.println(a + b);
        }
    }
}
   // operators and control statement
   // if or else


@SuppressWarnings("unused")
class OperatorsAndControlStatement {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter Age:");
            int age = sc.nextInt();
            if (age < 18) {
                System.out.println("Users cannot vote");
            } else {
                System.out.println("Users can vote");
            }
        }
    }
}

@SuppressWarnings("unused")
class Datatype {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
         System.out.print("Enter name :");
        String name = sc.nextLine();

        System.out.println("Enter age :");
        int age = sc.nextInt();

        
        System.out.println("CGPA :");
        float cgpa = sc.nextFloat();

        System.out.println("Grade :");
        String grade = sc.next();

        System.out.println("student details");

        System.out.println("Name :"+name+"\nAge :"+age+"\nCGPA :"+cgpa+"\nGrade :"+grade);

        sc.close();

        }
    }
}
    