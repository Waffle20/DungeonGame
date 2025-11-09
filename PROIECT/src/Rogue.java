import java.util.Random;

public class Rogue extends Character {
    public Rogue(String name,Integer experience,int lvl) {
        super(name, experience, lvl);
        this.strength = 7;
        this.charisma = 6;
        this.dexterity = 10 + new Random().nextInt(lvl);
        this.earthImmune = true;
    }

    @Override
    public int getDamage() {
        if(dexterity > 20){
            Random rand = new Random();
            if(rand.nextInt(2) == 1){
                return (dexterity*2+strength)*2;
            }
        }
        return dexterity*2+strength;
    }
       @Override
    public void receiveDamage(int damage) {
        if(charisma >10 && strength> 10){
            Random rand = new Random();
            if(rand.nextInt(2) == 1) {
            damage/=2;
            halfdmg = true;
            }
            else {
                halfdmg = false;
            }
        }
        this.currentHealth = Math.max(0, this.currentHealth - damage);
    }
}