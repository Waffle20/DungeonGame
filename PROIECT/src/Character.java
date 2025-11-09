public abstract class Character extends Entity {
    protected String name;
    protected int experience;
    protected int level;
    protected int strength;
    protected int charisma;
    protected int dexterity;

    public Character(String name, int experience, int lvl) {
        super(lvl*20,lvl*15);
        this.name = name;
        this.experience = experience;
        this.level = lvl;
    }

    @Override
    public String getName() {
        return name;
    }
    public int getExperience() {
        return experience;
    }
    public int getLevel() {
        return level;
    }

    public void levelUp(Class<? extends Character> aClass) {
        this.level++;
        this.maxHealth += 10;
        this.maxMana += 5;
        this.strength += 3;
        this.charisma += 3;
        this.dexterity += 3;
        this.experience -= 60;
        if(aClass.equals(Warrior.class)){
            this.strength += 3;
        }
        if(aClass.equals(Mage.class)){
            this.charisma += 3;
        }
        if(aClass.equals(Rogue.class)){
            this.dexterity += 3;
        }
    }

}
