import java.io.Serializable;

public class Weapon extends Item implements Serializable {
    private int damage;
    private int durability;

    public Weapon(String name, int damage, int durability) {
        super(name);
        this.damage = damage;
        this.durability = durability;
    }

    public int getDamage() {
        return damage;
    }

    public int getDurability() {
        return durability;
    }

    @Override
    public String getDescription() {
        return "Weapon: " + name + " | Damage: " + damage + " | Durability: " + durability;
    }
}