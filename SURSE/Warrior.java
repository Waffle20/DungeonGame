import java.util.Random;

public class Warrior extends Character {

    public Warrior(String name,Integer experience,int lvl) {
        super(name, experience, lvl);
        this.strength = 10 + new Random().nextInt(lvl);
        this.charisma = 5;
        this.dexterity = 7;
        this.fireImmune = true;
    }
    public Warrior(String name,Integer experience,int lvl,int strength) {
        super(name, experience, lvl);
        this.strength = strength;
        this.charisma = 5;
        this.dexterity = 7;
        this.fireImmune = true;
    }
    @Override
    public int getDamage() {
        critdmg = false;
        if(strength > 20){
            Random rand = new Random();
            if(rand.nextInt(2) == 1){
                critdmg = true;
                return (strength*2+dexterity)*2;
            }
        }
        return strength*2+dexterity;
    }
       @Override
    public void receiveDamage(int damage) {
           if(charisma >10 && dexterity> 10){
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