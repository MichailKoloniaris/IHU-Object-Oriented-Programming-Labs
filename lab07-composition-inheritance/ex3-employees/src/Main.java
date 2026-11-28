public class Main {

    public static void main(String[] args) {
        // 6 employees, 2 of each category
        Ypallilos[] ypalliloi = {
                new Oromisthios("Γιώργος Παπαδόπουλος", 1001, "Αποθηκάριος", "Εγνατίας 12, Θεσσαλονίκη", 120),
                new Oromisthios("Ελένη Γεωργίου", 1002, "Καθαρίστρια", "Τσιμισκή 40, Θεσσαλονίκη", 80),
                new Misthotos("Μαρία Ιωάννου", 2001, "Λογίστρια", "Αγγελάκη 5, Θεσσαλονίκη", 2, 7),
                new Misthotos("Κώστας Δημητρίου", 2002, "Προγραμματιστής", "Μητροπόλεως 18, Θεσσαλονίκη", 0, 2),
                new Proistamenos("Νίκος Αθανασίου", 3001, "Διευθυντής πωλήσεων", "Βασ. Όλγας 101, Θεσσαλονίκη", 3, 12),
                new Proistamenos("Άννα Νικολάου", 3002, "Προϊσταμένη λογιστηρίου", "Ερμού 22, Θεσσαλονίκη", 1, 9)
        };

        double synolo = 0;
        for (Ypallilos y : ypalliloi) {
            System.out.println(y);   // calls the toString of the actual class
            synolo += y.apodoxes();
        }
        System.out.println();
        System.out.printf("Σύνολο αποδοχών: %.2f €%n", synolo);
    }
}
