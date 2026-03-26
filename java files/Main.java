import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("generate or load: ");
        String[] input = scanner.nextLine().split(" ");
        if (input[0].equalsIgnoreCase("generate")) {
            Dungeon dungeon = new Dungeon();
            dungeon.generate();
            dungeon.print();
            dungeon.save(input[1]);
            System.out.println("Saved to " + input[1]);
        } else if (input[0].equalsIgnoreCase("load")) {
            System.out.println("Loading " + input[1] + "...");
            Dungeon dungeon = Dungeon.load(input[1]);
            if (dungeon != null) {
                dungeon.print();
            }
        } else {
            System.out.println("Invalid command.");
        }
        scanner.close();
    }
}