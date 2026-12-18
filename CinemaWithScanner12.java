import java.util.Scanner;

public class CinemaWithScanner12 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int row, col;
        String name, choice;
        String[][] audience = new String[4][2];

        while(true){
            System.out.print("Enter name: ");
            name = input.nextLine();
            System.out.print("Enter row: ");
            row = input.nextInt();
            System.out.print("Enter column: ");
            col = input.nextInt();
            input.nextLine();

            audience[row - 1][col - 1] = name;

            System.out.print("Add another audience member? (y/n): ");
            choice = input.nextLine();

            if(choice.equalsIgnoreCase("n")){
                break;
            }
        }
    }
} 
