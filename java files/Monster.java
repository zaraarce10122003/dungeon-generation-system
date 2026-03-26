import java.io.Serializable;

public class Monster implements Serializable {
    private String type;
    private int health;
    private Weapon weapon;

    public Monster(String type, int health, Weapon weapon) {
        this.type = type;
        this.health = health;
        this.weapon = weapon;
    }

    public String getType() {
        return type;
    }

    public int getHealth() {
        return health;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public String getDescription() {
        return "Monster: " + type + " | Health: " + health + " | Weapon: [" + weapon.getDescription() + "]";
    }
}