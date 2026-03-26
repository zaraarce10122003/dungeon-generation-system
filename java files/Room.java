import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Room implements Serializable {
    private List<Item> items;
    private List<Monster> monsters;

    public Room() {
        items = new ArrayList<>();
        monsters = new ArrayList<>();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void addMonster(Monster monster) {
        monsters.add(monster);
    }

    public List<Item> getItems() {
        return items;
    }

    public List<Monster> getMonsters() {
        return monsters;
    }

    public String describeContents() {
        StringBuilder sb = new StringBuilder();
        for (Item item : items) {
            sb.append("    ").append(item.getDescription()).append("\n");
        }
        for (Monster monster : monsters) {
            sb.append("    ").append(monster.getDescription()).append("\n");
        }
        return sb.toString();
    }
}