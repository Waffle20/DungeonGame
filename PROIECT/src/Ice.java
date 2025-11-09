import java.util.Random;

public class Ice extends Spell {
    public Ice() {
        super(new Random().nextInt(20)+5, new Random().nextInt(25));
    }
}