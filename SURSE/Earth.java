import java.util.Random;

public class Earth extends Spell {
    public Earth() {
        super(new Random().nextInt(20)+5, new Random().nextInt(25));
    }
}