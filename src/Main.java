import service.PlagiarismService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PlagiarismService service = new PlagiarismService();

        while (true) {
            System.out.println("1: Add Directory  2: Compute  3: Export  0: Exit");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Directory path: ");
                String dir = sc.nextLine();
                try {
                    service.addDirectory(dir);
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } else if (choice == 2) {
                service.computeSimilarity();
            } else if (choice == 3) {
                try {
                    service.exportReport();
                } catch (Exception e) {
                    System.out.println("Export error: " + e.getMessage());
                }
            } else if (choice == 0) {
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}
