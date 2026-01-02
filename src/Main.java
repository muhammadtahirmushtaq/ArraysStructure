public class Main {
    public static void main(String[] args) {
        scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int count = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[count]; // Array of objects

        // Using for loop to handle each student
        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Enter details for Student " + (i + 1) + " ---");
            students[i] = new Student();
            students[i].inputData(sc);
            students[i].calculateTotal();
        }

        System.out.println("\n===== Students Report =====");