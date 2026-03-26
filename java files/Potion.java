import java.io.Serializable;

public class Potion extends Item implements Serializable {
    private String effectType;
    private int uses;
    private int quality;

    public Potion(String effectType, int uses, int quality) {
        super(effectType.substring(0, 1).toUpperCase() + effectType.substring(1) + " Potion");
        this.effectType = effectType;
        this.uses = uses;
        this.quality = quality;
    }

    public String getEffectType() {
        return effectType;
    }

    public int getUses() {
        return uses;
    }

    public int getQuality() {
        return quality;
    }

    @Override
    public String getDescription() {
        return "Potion: " + effectType + " | Uses: " + uses + " | Quality: " + quality;
    }
}