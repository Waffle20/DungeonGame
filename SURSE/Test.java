public class Test {
    public void testaredubludmg(){
        Warrior warrior=new Warrior("Warrior1",10,10,21);
        int i = warrior.getDamage();
        int j = 0;
        while(warrior.critdmg)
            i = warrior.getDamage();
        System.out.println("Damage inainte : " + i);
        while(!warrior.critdmg) {
            i = warrior.getDamage();
            j++;
        }
        System.out.println("Damage cu dublu dmg :" + i + " a luat " + j + " repetitii.");
    }
    public static void main(String[] args) {
        Game game = new Game();
        game.run();
//        Test test=new Test();
//        test.testaredubludmg();
    }
}
