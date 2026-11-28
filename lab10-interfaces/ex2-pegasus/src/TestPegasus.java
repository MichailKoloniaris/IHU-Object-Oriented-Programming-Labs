public class TestPegasus {

    public static int random(int min, int max) {
        return min + (int) (Math.random() * (max - min + 1));
    }

    public static void main(String[] args) {
        // Horse array, so it can hold both Horse and Pegasus objects
        Horse[] Ranch = new Horse[5];
        for (int i = 0; i < Ranch.length; i++) {
            if (Math.random() < 0.5) {
                Ranch[i] = new Horse(random(1, 25), random(350, 700));
            } else {
                Ranch[i] = new Pegasus(random(1, 25), random(300, 600));
            }
        }

        // iBird array, so it can hold both Bird and Pegasus objects
        iBird[] Aviary = new iBird[5];
        for (int i = 0; i < Aviary.length; i++) {
            if (Math.random() < 0.5) {
                Aviary[i] = new Bird(random(1, 10), random(1, 50) / 10.0);
            } else {
                Aviary[i] = new Pegasus(random(1, 25), random(300, 600));
            }
        }

        System.out.println("Ranch:");
        for (int i = 0; i < Ranch.length; i++) {
            System.out.println(i + ": " + Ranch[i].getClass().getSimpleName() + " " + Ranch[i]);
            Ranch[i].whinny();
            Ranch[i].gallop();
            if (Ranch[i] instanceof Pegasus) {
                ((Pegasus) Ranch[i]).fly();
            }
        }

        System.out.println();
        System.out.println("Aviary:");
        for (int i = 0; i < Aviary.length; i++) {
            System.out.println(i + ": " + Aviary[i].getClass().getSimpleName() + " " + Aviary[i]);
            Aviary[i].fly();
            if (Aviary[i] instanceof Bird) {
                ((Bird) Aviary[i]).chirp();
            } else if (Aviary[i] instanceof Pegasus) {
                ((Pegasus) Aviary[i]).whinny();
                ((Pegasus) Aviary[i]).gallop();
            }
        }
    }
}
