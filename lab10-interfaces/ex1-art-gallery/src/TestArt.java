public class TestArt {
    static ProsPolisi[] ErgaProsPolisi = new ProsPolisi[10];
    static ProsMetafora[] ErgaProsMetafora = new ProsMetafora[10];

    public static int readInt(String msg, int min, int max) {
        System.out.print(msg);
        int x = UserInput.getInteger();
        while (x < min || x > max) {
            System.out.print("Wrong value. " + msg);
            x = UserInput.getInteger();
        }
        return x;
    }

    public static int firstEmpty(Object[] a) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == null) return i;
        }
        return -1;
    }

    public static boolean isEmpty(Object[] a) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] != null) return false;
        }
        return true;
    }

    // 1. Enter one work of art
    public static void enterWork() {
        int pos = firstEmpty(ErgaProsPolisi);
        if (pos == -1) {
            System.out.println("The catalogue is full (10 works of art).");
            return;
        }
        int type = readInt("1. Photograph  2. Painting : ", 1, 2);
        System.out.print("Give description: ");
        String perigrafi = UserInput.getString();
        int timi = readInt("Give price in cents: ", 0, Integer.MAX_VALUE);
        if (type == 1) {
            int egxromi = readInt("Colour photograph? (1 = yes, 0 = no): ", 0, 1);
            ErgaProsPolisi[pos] = new Photograph(perigrafi, timi, egxromi == 1);
        } else {
            System.out.print("Give technique: ");
            String texnotropia = UserInput.getString();
            ErgaProsPolisi[pos] = new Painting(perigrafi, timi, texnotropia);
        }
        System.out.println("Work of art saved in position " + pos);
    }

    // 2. Move a sold work from the catalogue to the delivery list
    public static void prepareDelivery() {
        if (isEmpty(ErgaProsPolisi)) {
            System.out.println("There are no works of art for sale.");
            return;
        }
        int dest = firstEmpty(ErgaProsMetafora);
        if (dest == -1) {
            System.out.println("The delivery list is full.");
            return;
        }
        displayAll();
        int pos = readInt("Give position of the work of art: ", 0, ErgaProsPolisi.length - 1);
        while (ErgaProsPolisi[pos] == null) {
            pos = readInt("This position is empty. Give position of the work of art: ", 0, ErgaProsPolisi.length - 1);
        }
        int eythrausto = readInt("Fragile? (1 = yes, 0 = no): ", 0, 1);
        int ogkos = readInt("Give volume (cm3): ", 0, Integer.MAX_VALUE);
        int varos = readInt("Give weight (g): ", 0, Integer.MAX_VALUE);
        ErgaProsMetafora[dest] = new AgoraParadosi(ErgaProsPolisi[pos], eythrausto == 1, ogkos, varos);
        ErgaProsPolisi[pos] = null;   // sold, no longer available
        System.out.println("Ready for delivery: " + ErgaProsMetafora[dest]);
    }

    // 3. Remove a delivered work from the delivery list
    public static void deliver() {
        if (isEmpty(ErgaProsMetafora)) {
            System.out.println("There are no works of art to be delivered.");
            return;
        }
        displayDeliveries();
        int pos = readInt("Give position of the work to deliver: ", 0, ErgaProsMetafora.length - 1);
        while (ErgaProsMetafora[pos] == null) {
            pos = readInt("This position is empty. Give position of the work to deliver: ", 0, ErgaProsMetafora.length - 1);
        }
        System.out.println("Delivered: " + ErgaProsMetafora[pos]);
        ErgaProsMetafora[pos] = null;
    }

    public static void displayPhotographs() {
        for (int i = 0; i < ErgaProsPolisi.length; i++) {
            if (ErgaProsPolisi[i] instanceof Photograph) {
                System.out.println(i + ": " + ErgaProsPolisi[i]);
            }
        }
    }

    public static void displayPaintings() {
        for (int i = 0; i < ErgaProsPolisi.length; i++) {
            if (ErgaProsPolisi[i] instanceof Painting) {
                System.out.println(i + ": " + ErgaProsPolisi[i]);
            }
        }
    }

    public static void displayAll() {
        for (int i = 0; i < ErgaProsPolisi.length; i++) {
            if (ErgaProsPolisi[i] != null) {
                System.out.println(i + ": " + ErgaProsPolisi[i]
                        + " (lowest price at 80%: " + ErgaProsPolisi[i].getElaxistiTimi(80) + ")");
            }
        }
    }

    public static void displayDeliveries() {
        for (int i = 0; i < ErgaProsMetafora.length; i++) {
            if (ErgaProsMetafora[i] != null) {
                System.out.println(i + ": " + ErgaProsMetafora[i]);
            }
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println();
            System.out.println("Menu");
            System.out.println("1. Enter work of art");
            System.out.println("2. Prepare work of art for delivery");
            System.out.println("3. Deliver work of art");
            System.out.println("4. Display all available photographs");
            System.out.println("5. Display all available paintings");
            System.out.println("6. Display all available works of art");
            System.out.println("7. Display all works of art to be delivered");
            System.out.println("8. End program");
            choice = readInt("Enter selection (1-8) : ", 1, 8);

            // Options 4-6 need at least one work for sale, option 7 one to be delivered
            if (choice >= 4 && choice <= 6 && isEmpty(ErgaProsPolisi)) {
                System.out.println("There are no works of art for sale.");
                continue;
            }
            if (choice == 7 && isEmpty(ErgaProsMetafora)) {
                System.out.println("There are no works of art to be delivered.");
                continue;
            }

            switch (choice) {
                case 1: enterWork(); break;
                case 2: prepareDelivery(); break;
                case 3: deliver(); break;
                case 4: displayPhotographs(); break;
                case 5: displayPaintings(); break;
                case 6: displayAll(); break;
                case 7: displayDeliveries(); break;
            }
        } while (choice != 8);
    }
}
