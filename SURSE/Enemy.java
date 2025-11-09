import java.util.Random;

public class Enemy extends Entity {
    private String name;

    public Enemy(String name, int maxHealth, int maxMana) {
        super(maxHealth, maxMana);
        this.name = name;
        Random rand = new Random();
        int x = rand.nextInt(2);
        if(x == 1)
            this.earthImmune=true;
        x = rand.nextInt(2);
        if(x == 1)
            this.iceImmune=true;
        x = rand.nextInt(2);
        if(x == 1)
            this.fireImmune=true;

    }
       @Override
    public void receiveDamage(int damage) {
        Random rand = new Random();
        halfdmg=false;
        if(rand.nextInt(2) == 1){
            halfdmg = true;
            this.currentHealth = Math.max(0, this.currentHealth - (damage/2));
        }
        else {
            halfdmg = false;
            this.currentHealth = Math.max(0, this.currentHealth - damage);
        }
    }

    @Override
    public int getDamage() {
        Random random = new Random();
        critdmg = false;
        int basicsmg = (random.nextInt(20) + 10);
        if(random.nextInt(2) == 1){
            critdmg = true;
            return basicsmg * 2;
        }
        critdmg = false;
        return basicsmg;
    }

    @Override
    public String getName() {
        return name;
    }
}
