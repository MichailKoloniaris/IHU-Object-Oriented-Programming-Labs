import java.util.Random;
import java.util.Scanner;

public class Main {
    private static final Random rand = new Random();

    // Random 10-digit number of the form X?????????, X = 2 (landline) or 6 (mobile)
    public static String tyxaiosArithmos(boolean kinito) {
        StringBuilder sb = new StringBuilder(kinito ? "6" : "2");
        for (int i = 0; i < 9; i++) {
            sb.append(rand.nextInt(10));
        }
        return sb.toString();
    }

    public static int diavasePlithos(String[] args) {
        if (args.length > 0) {
            try {
                int n = Integer.parseInt(args[0]);
                if (n > 0) return n;
            } catch (NumberFormatException e) {
                System.out.println("Μη έγκυρο N στη γραμμή εντολών.");
            }
        }
        Scanner sc = new Scanner(System.in);
        int n = 0;
        while (n <= 0) {
            System.out.print("Δώσε το πλήθος των τηλεφώνων N: ");
            if (sc.hasNextInt()) {
                n = sc.nextInt();
            } else {
                sc.next();
            }
        }
        return n;
    }

    public static void main(String[] args) {
        int N = diavasePlithos(args);

        // The company's phones: 60% landlines, 40% mobiles
        Tilefono[] tilefona = new Tilefono[N];
        for (int i = 0; i < N; i++) {
            if (rand.nextDouble() < 0.6) {
                tilefona[i] = new Stathero(tyxaiosArithmos(false), 0, 0);
            } else {
                tilefona[i] = new Kinitio(tyxaiosArithmos(true), 0, 0);
            }
        }

        // F random calls (100-2000), each lasting 5-600 seconds
        int F = 100 + rand.nextInt(1901);
        for (int k = 0; k < F; k++) {
            Tilefono apo = tilefona[rand.nextInt(N)];
            String pros = tyxaiosArithmos(rand.nextBoolean());
            int diarkeia = 5 + rand.nextInt(596);
            apo.dial(pros, diarkeia);   // polymorphic call
        }

        int deutStathera = 0, deutKinita = 0;
        double kostosStathera = 0, kostosKinita = 0;
        double kostosProsStathera = 0, kostosProsKinita = 0;

        System.out.println();
        System.out.println("Έγιναν " + F + " κλήσεις.");
        System.out.println();
        System.out.println("i. Κατάλογος τηλεφώνων");
        System.out.printf("%-4s %-10s %-8s %10s%n", "#", "Αριθμός", "Τύπος", "Κόστος €");
        for (int i = 0; i < N; i++) {
            Tilefono t = tilefona[i];
            System.out.printf("%-4d %-10s %-8s %10.2f%n",
                    i + 1, t.getArithmos(), Tilefono.typos(t.getArithmos()), t.synolikoKostos());

            if (t instanceof Stathero) {
                deutStathera += t.synolikaDeuterolepta();
                kostosStathera += t.synolikoKostos();
            } else {
                deutKinita += t.synolikaDeuterolepta();
                kostosKinita += t.synolikoKostos();
            }
            kostosProsStathera += t.cost(false);
            kostosProsKinita += t.cost(true);
        }

        System.out.println();
        System.out.printf("ii.  Σταθερά: %d δευτ., κόστος %.2f €%n", deutStathera, kostosStathera);
        System.out.printf("iii. Κινητά: %d δευτ., κόστος %.2f €%n", deutKinita, kostosKinita);
        System.out.printf("iv.  Συνολικό κόστος κλήσεων προς σταθερά: %.2f €%n", kostosProsStathera);
        System.out.printf("v.   Συνολικό κόστος κλήσεων προς κινητά: %.2f €%n", kostosProsKinita);
        System.out.printf("vi.  Συνολικά έξοδα επιχείρησης: %.2f €%n", kostosProsStathera + kostosProsKinita);
    }
}
