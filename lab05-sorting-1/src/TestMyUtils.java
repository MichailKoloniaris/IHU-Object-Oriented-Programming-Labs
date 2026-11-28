public class TestMyUtils {
    public static void main (String[] args) {
        Foititis foitites[] = new Foititis[10];
        foitites[0] = new Foititis("Kostas","Papadopoulos",2019043,(short) 2019);
        foitites[1] = new Foititis("Mixahl","Koloniaris",2019063,(short) 2019);
        foitites[2] = new Foititis("Vasilis","Karras",2019210,(short) 2019);
        foitites[3] = new Foititis("Iasonas","Nikas",2021024,(short) 2020);
        foitites[4] = new Foititis("Giannhs","Mpezos",2020144,(short) 2020);
        foitites[5] = new Foititis("Panagiotis","Rigopoulos",2021069,(short) 2021);
        foitites[6] = new Foititis("Athanasios","Parios",2021014,(short) 2021);
        foitites[7] = new Foititis("Maria","Dimitropoulou",2021123,(short) 2022);
        foitites[8] = new Foititis("Georgios","Papadopoulos",2023032,(short) 2023);
        foitites[9] = new Foititis("Marina","Satti",2024043,(short) 2024);

        int result1 = MyUtils.anazitisiMeEpwnymo(foitites,"Koloniaris");
        System.out.println("MyUtils.anazitisiMeEpwnymo(): " + result1);
        if (result1 != -1){
            System.out.println(foitites[result1].toString());
        }

        int result2 = MyUtils.anazitisiMeArMitrwou(foitites,2023032);
        System.out.println("MyUtils.anazitisiMeArMitrwou(): "+ result2);
        if (result2 != -1){
            System.out.println(foitites[result2].toString());
        }

        int result3 = MyUtils.anadromiAnazMeArithMitrwou(foitites,0,foitites.length - 1,2024043);
        System.out.println("MyUtils.anadromiAnazMeArithMitrwou(): " + result3);
        if (result3 != -1) {
            System.out.println(foitites[result3].toString());
        }

        MyUtils.bubbleSortEE(foitites);
        System.out.println("MyUtils.selectSortEponymo(foitites):");
        for (int i = 0; i < foitites.length; i++) {
            System.out.println(foitites[i].toString());
        }






    }
}
