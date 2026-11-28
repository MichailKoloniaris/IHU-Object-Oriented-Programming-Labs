import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    // Reads an integer from the keyboard, asking again until a valid value in [min, max] is given
    public static int diavaseAkeraio(String minima, int min, int max) {
        int n = min - 1;
        while (n < min || n > max) {
            System.out.print(minima);
            if (sc.hasNextInt()) {
                n = sc.nextInt();
            } else {
                sc.next();
            }
        }
        return n;
    }

    public static Vehicle epiloghOximatos(Vehicle[] oximata) {
        int thesi = diavaseAkeraio("Θέση αυτοκινήτου (1-" + oximata.length + "): ", 1, oximata.length);
        return oximata[thesi - 1];
    }

    public static void main(String[] args) {
        // 2.1 Create 3 composite objects using the constructors
        Vehicle[] oximata = new Vehicle[3];
        oximata[0] = new Vehicle(2015, new SystimaDieythynsis(), new Mihani(1400, 90));
        oximata[1] = new Vehicle(2019, new SystimaDieythynsis(), new Mihani(1600, 120));
        oximata[2] = new Vehicle(2022, new SystimaDieythynsis(), new Mihani(2000, 190));

        // 2.2 Owner and plate number via the set methods
        oximata[0].setIdioktitis("Γιώργος Παπαδόπουλος");
        oximata[0].setArKykloforias("ΝΗΒ-1234");
        oximata[1].setIdioktitis("Μαρία Ιωάννου");
        oximata[1].setArKykloforias("ΘΕΣ-5678");
        oximata[2].setIdioktitis("Νίκος Αθανασίου");
        oximata[2].setArKykloforias("ΙΚΤ-9012");

        System.out.println("Αυτοκίνητα:");
        for (int i = 0; i < oximata.length; i++) {
            System.out.println((i + 1) + ". " + oximata[i]);
        }

        // 2.3 Queries about one car
        int epilogi = -1;
        while (epilogi != 0) {
            System.out.println();
            System.out.println("1. Κυβισμός αυτοκινήτου");
            System.out.println("2. Ιπποδύναμη αυτοκινήτου");
            System.out.println("3. Ιδιοκτήτης και έτος κατασκευής");
            System.out.println("4. Οδήγηση (μηνύματα λειτουργίας)");
            System.out.println("0. Έξοδος");
            epilogi = diavaseAkeraio("Επιλογή: ", 0, 4);

            if (epilogi == 0) {
                break;
            }
            Vehicle v = epiloghOximatos(oximata);
            switch (epilogi) {
                case 1:
                    System.out.println("Κυβισμός: " + v.getEng().getKyvismos() + " cc");
                    break;
                case 2:
                    System.out.println("Ιπποδύναμη: " + v.getEng().getIppodynami() + " hp");
                    break;
                case 3:
                    System.out.println("Ιδιοκτήτης: " + v.getIdioktitis()
                            + ", έτος κατασκευής: " + v.getEtosKat());
                    break;
                case 4:
                    v.vazeiEmpros();
                    v.striveiAristera();
                    v.striveiDexia();
                    v.svynei();
                    break;
            }
        }
    }
}
