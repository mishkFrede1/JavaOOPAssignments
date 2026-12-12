
public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if(condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Microbe m1 = new Microbe("Bob", "E.coli", 70, 2.0);

        check("Constructor initializes fields",
            m1.getName().equals("Bob") &&
            m1.getSpecies().equals("E.coli") &&
            m1.getEnergy() == 70 &&
            m1.getSize() == 2.0);

        check("Microbe starts alive", m1.isAlive() && m1.getGeneration() == 1);

        m1.eat(20);

        check("Eating increases energy", m1.getEnergy() == 90);

        Microbe daughter = m1.divide();

        check("Division creates daughter",
            daughter != null &&
            daughter.getGeneration() == 2 &&
            daughter.getEnergy() == 45);

        check("Parent loses half energy", m1.getEnergy() == 45);

                

        Microbe m2 = new Microbe("Zero", "E.coli", 0, 0.5);

        check("Energy 0 and size 0.5 are valid",
            m2.getEnergy() == 0 &&
            m2.getSize() == 0.5 &&
            m2.isAlive());

        Microbe m3 = new Microbe("Max", "Bacillus", 100, 10.0);

        check("Energy 100 and size 10.0 are valid", m3.getEnergy() == 100 && m3.getSize() == 10.0);

        m3.eat(100);

        check("Energy never exceeds 100",
            m3.getEnergy() == 100);

        check("Metabolism rounds up",
            new Microbe("Test", "E.coli", 50, 1.5).metabolism() == 5);

        // INVALID INPUT TESTS

        Microbe m4 = new Microbe("", "E.coli", 500, -3);

        check("Invalid constructor values use defaults",
            m4.getName().equals("microbe") &&
            m4.getEnergy() == 50 &&
            m4.getSize() == 1.0);

        check("Invalid species becomes unknown",
            new Microbe("Bob", " ", 50, 1.0).getSpecies().equals("unknown"));

        check("setName rejects blank names", !m4.setName("   ") && m4.getName().equals("microbe"));

        check("setSize rejects invalid values",
            !m4.setSize(15.0) &&
            !m4.setSize(Double.NaN) &&
            m4.getSize() == 1.0);

        check("Eating rejects non-positive food",
            !m4.eat(0) &&
            !m4.eat(-10) &&
            m4.getEnergy() == 50);



        PetriDish dish = new PetriDish("Test Dish", 3);

        Microbe a = new Microbe("A", "E.coli", 50, 1.0);
        Microbe b = new Microbe("B", "Bacillus", 60, 1.0);

        dish.add(a);
        dish.add(b);

        check("Dish adds microbes",
            dish.getCount() == 2 &&
            dish.get(0) == a &&
            dish.get(1) == b);

        check("Dish rejects invalid indexes", dish.get(-1) == null && dish.get(2) == null);

        check("Dish counts living microbes", dish.countAlive() == 2);

        check("Strongest returns most energetic microbe", dish.strongest() == b);

        PetriDish smallDish = new PetriDish("Small", 1);

        check("Dish rejects microbes when full", smallDish.add(a) && !smallDish.add(b));

        

        PetriDish tickDish = new PetriDish("Tick Test", 5);
        Microbe parent = new Microbe("Parent", "E.coli", 100, 0.5);

        tickDish.add(parent);

        int added = tickDish.tick();

        check("Tick increases tick number", tickDish.getTickNumber() == 1);

        check("Tick adds daughter", added == 1 && tickDish.getCount() == 2);

        check("Daughter has correct energy and generation",
            tickDish.get(1).getEnergy() == 49 &&
            tickDish.get(1).getGeneration() == 2);

        PetriDish removalDish = new PetriDish("Removal", 5);

        Microbe alive = new Microbe("Alive", "E.coli", 50, 1.0);
        Microbe dead = new Microbe("Dead", "E.coli", 0, 10.0);

        dead.live();

        removalDish.add(alive);
        removalDish.add(dead);

        check("Dead microbes are removed",
            removalDish.removeDead() == 1 &&
            removalDish.getCount() == 1 &&
            removalDish.get(0) == alive &&
            removalDish.get(1) == null);



        System.out.println("\n========================");
        System.out.println("Tests passed: " + passed);
        System.out.println("Tests failed: " + failed);
        System.out.println("========================");
    }
}
