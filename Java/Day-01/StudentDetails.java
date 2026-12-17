import java.util.Scanner;
public class StudentDetails {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name : ");
        String name = sc.nextLine();
        System.out.print("Enter your age : ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter your department : ");
        String department = sc.nextLine();
        System.out.print("Enter your CGPA : ");
        double cgpa = sc.nextDouble();
        System.out.println("--------------------Student Details-------------------");
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Department : " + department);
        System.out.println("CGPA : " + cgpa);
        sc.close();

    }
}
