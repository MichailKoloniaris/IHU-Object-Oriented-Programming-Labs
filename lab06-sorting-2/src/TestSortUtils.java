public class TestSortUtils {

    public static void display(Foititis[] p) {
        for (int i = 0; i < p.length; i++) {
            System.out.println(p[i].toString());
        }
    }

    public static void main(String[] args) {
        // 1. Name and surname are given in the constructor
        Foititis foitites[] = new Foititis[7];
        foitites[0] = new Foititis("Kostas", "Papadopoulos");
        foitites[1] = new Foititis("Mixahl", "Koloniaris");
        foitites[2] = new Foititis("Vasilis", "Karras");
        foitites[3] = new Foititis("Iasonas", "Nikas");
        foitites[4] = new Foititis("Giannhs", "Mpezos");
        foitites[5] = new Foititis("Maria", "Dimitropoulou");
        foitites[6] = new Foititis("Marina", "Satti");

        // 2. AM and year of entry are read right after, with the setters
        for (int i = 0; i < foitites.length; i++) {
            System.out.println(foitites[i].getOnoma() + " " + foitites[i].getEponymo() + ":");
            System.out.print("Give AM: ");
            foitites[i].setArMitroou(UserInput.getInteger());
            System.out.print("Give year of entry: ");
            foitites[i].setEtosEisagwgis(UserInput.getShort());
        }

        MyUtils.quickSortAM(foitites);
        System.out.println("MyUtils.quickSortAM(foitites):");
        display(foitites);

        MyUtils.mergeSortEponymo(foitites);
        System.out.println("MyUtils.mergeSortEponymo(foitites):");
        display(foitites);
    }
}
