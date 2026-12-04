public class App {
    public static void main(String[] args) {
        Warrior ivan = new Warrior(100, "Ivan", 10);
        Mage petr = new Mage(70, "Petr", 50);

        Unit[] units = new Unit[2];

        units[0] = ivan;
        units[1] = petr;

//        for (int i = 0; i < units.length; i++) {
//            units[i].showInfo();
//            System.out.println("====");
//
//            if(units[i] instanceof Mage) {
//                ((Mage) units[i]).test();
//            }
//        }

//        int count = 1;
//
//        while (units[0].isAlive() && units[1].isAlive()) {
//            System.out.println();
//            System.out.println("====================================");
//            System.out.println("Round " + count);
//
//            units[0].attack(units[1]);
//
//            if(units[1].isAlive()){
//                units[1].attack(units[0]);
//            }
//
//            for (Unit unit : units) {
//                unit.showInfo();
//            }
//
//            ++count;
//        }

        Tree test = new Tree();

        Fight[] fights = new Fight[3];

        fights[0] = ivan;
        fights[1] = petr;
        fights[2] = test;

        for (int i = 0; i < fights.length; i++) {

        }
    }
}
