public class Mage extends Unit {
    private int mp;

    public Mage(int hp, String name, int mp) {
        super(hp, name);

        this.mp = mp;
    }

    @Override
    public void showInfo() {
        super.showInfo();

        System.out.println("Mp - " + mp);
    }

    @Override
    public void applyDamage(int damage) {
        hp -= damage;
    }

    @Override
    public void attack(Unit u) {
        if (mp > 0) {
            u.applyDamage(10 * 3);

            mp -= 5;
        } else {
            applyDamage(3);
        }
    }

    public void test() {
        System.out.println("Test");
    }
}
