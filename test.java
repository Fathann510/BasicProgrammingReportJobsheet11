import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] audience = new String[4][2];
        int choice;

        do {
            System.out.println("\n===== MINI CINEMA =====");
            System.out.println("1. Enter audience data");
            System.out.println("2. Show the audience list");
            System.out.println("3. Exit");
            System.out.print("Choose menu: ");

            while (!sc.hasNextInt()) {
                System.out.print("Please enter a number: ");
                sc.nextLine();
            }
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                boolean addMore = true;

                while (addMore) {
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    int row;
                    int col;

                    while (true) {
                        System.out.print("Enter row (1-4): ");
                        while (!sc.hasNextInt()) {
                            System.out.print("Enter a valid row number: ");
                            sc.nextLine();
                        }
                        row = sc.nextInt();

                        System.out.print("Enter column (1-2): ");
                        while (!sc.hasNextInt()) {
                            System.out.print("Enter a valid column number: ");
                            sc.nextLine();
                        }
                        col = sc.nextInt();
                        sc.nextLine();

                        if (row < 1 || row > audience.length
                                || col < 1 || col > audience[row - 1].length) {
                            System.out.println("Invalid seat. Please try again.");
                        } else if (audience[row - 1][col - 1] != null) {
                            System.out.println("That seat is already taken. Choose another seat.");
                        } else {
                            break;
                        }
                    }

                    audience[row - 1][col - 1] = name;
                    System.out.println("Audience data saved.");

                    System.out.print("Add another audience member? (y/n): ");
                    addMore = sc.nextLine().equalsIgnoreCase("y");
                }
            } else if (choice == 2) {
                System.out.println("\n===== AUDIENCE LIST =====");
                for (int i = 0; i < audience.length; i++) {
                    System.out.print("Row " + (i + 1) + ": ");
                    for (int j = 0; j < audience[i].length; j++) {
                        if (audience[i][j] == null) {
                            System.out.print("***\t");
                        } else {
                            System.out.print(audience[i][j] + "\t");
                        }
                    }
                    System.out.println();
                }
            } else if (choice == 3) {
                System.out.println("Program closed.");
            } else {
                System.out.println("Invalid menu. Choose 1, 2, or 3.");
            }
        } while (choice != 3);

        sc.close();
    }
}