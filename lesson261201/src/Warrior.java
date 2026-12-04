public class Warrior extends Unit {
    private int armor;

    public Warrior(int hp, String name, int armor) {
        super(hp, name);

        this.armor = armor;
    }

    @Override
    public void showInfo() {
        super.showInfo();

        System.out.println("Armor - " + armor);
    }

    @Override
    public void applyDamage(int damage) {
        if (armor > 0) {
            hp -= damage / 2;
            --armor;
        } else {
            hp -= damage;
        }
    }

    @Override
    public void attack(Unit u) {
        u.applyDamage(10 + 7);
    }
}
