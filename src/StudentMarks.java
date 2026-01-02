import java.util.Scanner;

class Student {
    String name;
    int[] marks;
    int total;

    void inputData(Scanner sc) {
        System.out.print("Enter student name: ");
        name = sc.nextLine();

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        marks = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }
        sc.nextLine(); // consume newline
    }

    void calculateTotal() {
        total = 0;
        for (int i = 0; i < marks.length; i++) {
            total += marks;
        }
    }

    void display() {
        System.out.println("Student: " + name);



        System.out.println("Total Marks: " + total);
    }
}