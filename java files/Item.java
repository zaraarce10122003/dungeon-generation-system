import java.io.Serializable;

public abstract class Item implements Serializable {
    protected String name;

    public Item(String name) {
        this.name = name;
    }

    public abstract String getDescription();

    public String getName() {
        return name;
    }
}