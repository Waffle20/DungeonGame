import java.util.Random;

public class Fire extends Spell {

    public Fire() {
        super(new Random().nextInt(20)+5, new Random().nextInt(25));
    }
}