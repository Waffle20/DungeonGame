import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Entity implements Battle {
    protected int maxHealth, currentHealth;
    protected int maxMana, currentMana;
    protected ArrayList<Spell> spells;
    protected boolean fireImmune, iceImmune, earthImmune;
    protected boolean critdmg;
    protected boolean halfdmg;

    public Entity(int maxHealth, int maxMana) {
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.maxMana = maxMana;
        this.currentMana = maxMana;
        this.spells = new ArrayList<>();
    }
    public void AddSpells(){
        Random random = new Random();
        int numberOfSpells = random.nextInt(4) + 3;
        List<Spell> allSpells = new ArrayList<>();
        allSpells.add(new Fire());
        allSpells.add(new Ice());
        allSpells.add(new Earth());
        spells.add(new Fire());
        spells.add(new Ice());
        spells.add(new Earth());
        for (int i = 0; i < numberOfSpells - 3; i++) {
            Spell randomSpell = allSpells.get(random.nextInt(allSpells.size()));
            spells.add(randomSpell);
        }
    }

    public void regenerateHealth(int value) {
        this.currentHealth = Math.min(maxHealth, this.currentHealth + value);
    }

    public void regenerateMana(int value) {
        this.currentMana = Math.min(maxMana, this.currentMana + value);
    }

    public abstract String getName();

}
