import java.util.Scanner;

public class Loopexample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many students' info do you want to add? ");
        int n = sc.nextInt();
        sc.nextLine(); // clear buffer

        for (int i = 1; i <= n; i++) {
            System.out.println("\nEnter details for student " + i );

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine(); 

            System.out.print("Grade: ");
            String grade = sc.nextLine(); // clear buffer

            System.out.println("Student " + i + " Info: Name - " + name + ", Age - " + age + ", Grade - " + grade);
            System.out.println();
        }
    }
}