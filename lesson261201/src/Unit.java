public abstract class Unit implements Fight {
    protected int hp;
    private final String name;
    public static int count = 0;

    public Unit(int hp, String name) {
        this.hp = hp;
        this.name = name;

        ++count;
    }

    public Unit(Unit unit) {
        this(unit.hp, unit.name);
    }

    public void showInfo() {
        System.out.println();
        System.out.println(getClass().getName());
        System.out.println("Unit name - " + name);
        System.out.println("Hp - " + hp);
        //System.out.println("Count - " + count);
    }

    public int getHp() {
        return hp;
    }


    @Override
    public boolean equals(Object obj) {
        Unit u = (Unit) obj;

        return this.hp == u.hp && this.name.equals(u.name);
    }

    @Override
    public String toString() {
        return "Name = " + name + ", hp = " + hp;
    }

    public boolean isAlive() {
        return hp > 0;
    }
}
