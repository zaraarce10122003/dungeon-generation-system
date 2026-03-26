import java.io.*;
import java.util.Random;

public class Dungeon implements Serializable {
    private Room[][] grid;
    private int size = 10;

    public Dungeon() {
        grid = new Room[size][size];
    }

    public void generate() {
        Random rand = new Random();
        int x = size / 2;
        int y = size / 2;

        for (int i = 0; i < 60; i++) {
            if (grid[y][x] == null) {
                grid[y][x] = new Room();
            }

            int dir = rand.nextInt(4);
            if (dir == 0 && y > 0) y--;
            else if (dir == 1 && y < size - 1) y++;
            else if (dir == 2 && x > 0) x--;
            else if (dir == 3 && x < size - 1) x++;
        }
    }

    public void print() {
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (grid[y][x] == null) {
                    System.out.print("▩");
                } else {
                    System.out.print("▢");
                }
            }
            System.out.println();
        }
    }

    public void save(String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Dungeon load(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (Dungeon) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}