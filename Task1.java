import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your profession: ");
        String profession = sc.nextLine();

        System.out.print("Enter your age: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input! Age must be a number.");
            sc.close();
            return;
        }

        int age = sc.nextInt();
        if (age < 0) {
            System.out.println("Invalid input! Age cannot be negative.");
            sc.close();
            return;
        }
        System.out.println("\nUser Summary");
        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
        System.out.println("Profession : " + profession);

        if (age < 13) {
            System.out.println("Category   : You are a child.");
        } else if (age >= 13 && age <= 19) {
            System.out.println("Category   : You're a teenager.");
        } else if (age >= 20 && age <= 59) {
            System.out.println("Category   : You are an adult.");
        } else {
            System.out.println("Category   : You are a senior citizen.");
        }

        sc.close();
    }
}
