public class Main {

    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 20);

        Microbe m1 = new Microbe("Damir", "E.coli", 100, 1.0);
        Microbe m2 = new Microbe("Microbe A", "E.coli", 100, 1.0);
        Microbe m3 = new Microbe("Microbe B", "E.coli", 95, 1.5);
        Microbe m4 = new Microbe("Microbe C", "Bacillus", 65, 0.5);
        Microbe m5 = new Microbe("Microbe D", "Bacillus", 5, 10.0);
        Microbe m6 = new Microbe("Microbe E", "E.coli", 20, 10.0);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);

        System.out.println("Invalid input example:");
        System.out.println(invalid + "\n");

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);
        dish.add(m6);

        dish.printReport();

        for (int i = 1; i <= 10; i++) {
            System.out.println("\n========== TICK " + i + " ==========");

            if(i == 2) {
                System.out.println("Feeding all microbes...");
                dish.feedAll(25);
            }

            int daughters = dish.tick();
            System.out.println("Daughters added: " + daughters);

            dish.printReport();

            int removed = dish.removeDead();
            System.out.println("Dead microbes removed: " + removed);
        }

        System.out.println("\n========== FINAL RESULTS ==========");
        System.out.println(dish);

        Microbe strongest = dish.strongest();
        if(strongest != null) {
            System.out.println("Strongest: " + strongest);
        } else {
            System.out.println("Strongest: none");
        }
        System.out.printf("Average energy: %.1f \n", dish.averageEnergy());
    }
}