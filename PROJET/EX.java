import java.util.Scanner;

public class EX {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            try {
                System.out.println("\n--- Shape Calculator ---");
                System.out.println("1. Calculate Circle Area and Perimeter");
                System.out.println("2. Calculate Rectangle Area and Perimeter");
                System.out.println("3. Calculate Triangle Area and Perimeter");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");
                
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice == 4) break;

                Shapee shape = null;

                switch (choice) {
                    case 1:
                        System.out.print("Enter the radius: ");
                        shape = new Circlee(Double.parseDouble(scanner.nextLine()));
                        break;
                    case 2:
                        System.out.print("Enter width: ");
                        double w = Double.parseDouble(scanner.nextLine());
                        System.out.print("Enter height: ");
                        double h = Double.parseDouble(scanner.nextLine());
                        shape = new Rectanglee(w, h);
                        break;
                    case 3:
                        System.out.print("Enter base: ");
                        double b = Double.parseDouble(scanner.nextLine());
                        System.out.print("Enter height: ");
                        double th = Double.parseDouble(scanner.nextLine());
                        System.out.print("Enter side 1: ");
                        double s1 = Double.parseDouble(scanner.nextLine());
                        System.out.print("Enter side 2: ");
                        double s2 = Double.parseDouble(scanner.nextLine());
                        shape = new Trianglee(b, th, s1, s2);
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                        continue;
                }

                System.out.println("Area: " + shape.area());
                System.out.println("Perimeter: " + shape.perimeter());
                
                System.out.print("Do you want to draw the shape? (yes/no): ");
                if (scanner.nextLine().equalsIgnoreCase("yes")) {
                    shape.draw();
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter valid numerical values.");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
        scanner.close();
    }
}
