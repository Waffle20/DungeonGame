import java.util.Random;

public class Mage extends Character {
    public Mage(String name,Integer experience,int lvl) {
        super(name, experience, lvl);
        this.strength = 5;
        this.charisma = 10 + new Random().nextInt(lvl);
        this.dexterity = 6;
        this.iceImmune = true;

    }
    @Override
    public int getDamage() {
        if(charisma > 20){
            Random rand = new Random();
            if(rand.nextInt(2) == 1){
                critdmg = true ;
                return ((charisma*2+dexterity)*2);
            }
        }
        critdmg = false;
        return (charisma*2+dexterity);
    }
       @Override
    public void receiveDamage(int damage) {
           if(strength >10 && dexterity> 10){
               Random rand = new Random();
               if(rand.nextInt(2) == 1) {
                   damage/=2;
                   halfdmg = true;
               }
               else{
                   halfdmg = false;
               }
           }
        this.currentHealth = Math.max(0, this.currentHealth - damage);
    }
}