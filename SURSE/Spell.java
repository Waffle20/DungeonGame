public abstract class Spell {
    protected int damage;
    protected int manaCost;

    public Spell(int damage, int manaCost) {
        this.damage = damage;
        this.manaCost = manaCost;
    }

    public int getDamage() {
        return damage;
    }

    public int getManaCost() {
        return manaCost;
    }
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " (Damage: " + damage + ", Mana Cost: " + manaCost + ")";
    }
    public String getType(){
        if(this.getClass() == Fire.class){
            return "Fire";
        }
        if(this.getClass() == Ice.class){
            return "Ice";
        }
        if(this.getClass() == Earth.class){
            return "Earth";
        }
        return "Unknown";
    }
}

