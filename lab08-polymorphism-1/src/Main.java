import java.util.Scanner;

public class Main {
    private static final String[] ONOMATA = {
            "Γιώργος Παπαδόπουλος", "Μαρία Ιωάννου", "Νίκος Αθανασίου", "Ελένη Γεωργίου",
            "Κώστας Δημητρίου", "Άννα Νικολάου", "Δημήτρης Κωνσταντίνου", "Σοφία Παππά"
    };
    // Letters that exist in both the Greek and Latin alphabets (licence plates)
    private static final String GRAMMATA = "ΑΒΕΖΗΙΚΜΝΟΡΤΥΧ";

    // Random integer in [min, max] using Math.random()
    public static int tyxaios(int min, int max) {
        return min + (int) (Math.random() * (max - min + 1));
    }

    public static String tyxaioOnoma() {
        return ONOMATA[tyxaios(0, ONOMATA.length - 1)];
    }

    // Plate number in the form ΑΒΓ-1234
    public static String tyxaiaPinakida() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append(GRAMMATA.charAt(tyxaios(0, GRAMMATA.length() - 1)));
        }
        sb.append('-').append(tyxaios(1000, 9999));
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
            System.out.print("Δώσε το πλήθος των οχημάτων N: ");
            if (sc.hasNextInt()) {
                n = sc.nextInt();
            } else {
                sc.next();
            }
        }
        return n;
    }

    // Creates a vehicle of the given kind (0 = Car, 1 = Truck, 2 = Motorcycle)
    public static Vehicle neoOxima(int eidos) {
        String idioktitis = tyxaioOnoma();
        String pinakida = tyxaiaPinakida();
        int etos = tyxaios(2000, 2025);
        SystimaDieythynsis sd = new SystimaDieythynsis();

        switch (eidos) {
            case 0:
                return new Car(idioktitis, pinakida, etos, sd,
                        new Mihani(tyxaios(10, 25) * 100, tyxaios(70, 250)), tyxaios(0, 1) == 0 ? 3 : 5);
            case 1:
                return new Truck(idioktitis, pinakida, etos, sd,
                        new Mihani(tyxaios(60, 160) * 100, tyxaios(250, 600)), tyxaios(2, 5));
            default:
                return new Motorcycle(idioktitis, pinakida, etos, sd,
                        new Mihani(tyxaios(1, 12) * 100, tyxaios(10, 200)), Math.random() < 0.2);
        }
    }

    public static void main(String[] args) {
        int N = diavasePlithos(args);

        // 70% cars, 15% trucks, the remaining 15% motorcycles
        int arCars = (int) Math.round(N * 0.70);
        int arTrucks = Math.min((int) Math.round(N * 0.15), N - arCars);
        int arMotorcycles = N - arCars - arTrucks;

        // Each vehicle goes into a random empty position of the array
        Vehicle[] oximata = new Vehicle[N];
        int[] plithos = {arCars, arTrucks, arMotorcycles};
        for (int eidos = 0; eidos < plithos.length; eidos++) {
            for (int k = 0; k < plithos[eidos]; k++) {
                int thesi;
                do {
                    thesi = (int) (Math.random() * N);
                } while (oximata[thesi] != null);
                oximata[thesi] = neoOxima(eidos);
            }
        }

        System.out.println();
        System.out.println(N + " οχήματα: " + arCars + " αυτοκίνητα, " + arTrucks
                + " φορτηγά, " + arMotorcycles + " μοτοσικλέτες");
        System.out.println();
        for (int i = 0; i < N; i++) {
            System.out.printf("%3d. %s%n", i + 1, oximata[i]);
        }

        // Polymorphism: which drive() runs depends on the actual type
        System.out.println();
        System.out.println("drive():");
        for (int i = 0; i < N; i++) {
            System.out.printf("%3d. ", i + 1);
            oximata[i].drive();
        }

        // Transfer ownership of a random vehicle
        System.out.println();
        Vehicle v = oximata[tyxaios(0, N - 1)];
        System.out.println("transferOwnership() για το " + v.getArKykloforias() + ":");
        String neos = tyxaioOnoma();
        while (neos.equals(v.getIdioktitis())) {
            neos = tyxaioOnoma();
        }
        v.transferOwnership(neos);
        v.drive();
    }
}
