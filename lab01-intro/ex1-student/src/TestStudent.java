public class TestStudent {
    public static void compareThreeStudentMarks(Student s1, Student s2, Student s3) {
        if (s1.getVathTelikos() > s2.getVathTelikos()){
            if (s1.getVathTelikos() > s3.getVathTelikos() && s2.getVathTelikos() > s3.getVathTelikos()){
                System.out.println(s1.getOnoma() + " " + s1.getEpitheto() + " " + s1.getVathTelikos() + "\n" + s2.getOnoma() + " " + s2.getEpitheto() + " " + s2.getVathTelikos() + "\n" + s3.getOnoma() + " " + s3.getEpitheto() + " " + s3.getVathTelikos());
            }
            else{
                System.out.println(s1.getOnoma() + " " + s1.getEpitheto() + " " + s1.getVathTelikos() + "\n" + s3.getOnoma() + " " + s3.getEpitheto() + " " + s3.getVathTelikos() + "\n" + s3.getOnoma() + " " + s2.getEpitheto() + " " + s2.getVathTelikos());
            }
        } else if (s2.getVathTelikos() > s1.getVathTelikos()) {
            if (s2.getVathTelikos() > s3.getVathTelikos() && s1.getVathTelikos() > s3.getVathTelikos()) {
                System.out.println(s2.getOnoma() + " " + s2.getEpitheto() + " " + s2.getVathTelikos() + "\n" + s1.getOnoma() + " " + s1.getEpitheto() + " " + s1.getVathTelikos() + "\n" + s3.getOnoma() + " " + s3.getEpitheto() + " " + s3.getVathTelikos());
            }
            else{
                System.out.println(s2.getOnoma() + " " + s2.getEpitheto() + " " + s2.getVathTelikos() + "\n" + s3.getOnoma() + " " + s3.getEpitheto() + " " + s3.getVathTelikos() + "\n" + s2.getOnoma() + " " + s2.getEpitheto() + " " + s2.getVathTelikos());
            }

        } else if (s3.getVathTelikos() > s1.getVathTelikos()) {
            if (s3.getVathTelikos() > s2.getVathTelikos() && s1.getVathTelikos() > s2.getVathTelikos()) {
                System.out.println(s3.getOnoma() + " " + s3.getEpitheto() + " " + s3.getVathTelikos() + "\n" + s1.getOnoma() + " " + s1.getEpitheto() + " " + s1.getVathTelikos() + "\n" + s2.getOnoma() + " " + s2.getEpitheto() + " " + s2.getVathTelikos());
            }
            else{
                System.out.println(s3.getOnoma() + " " + s3.getEpitheto() + " " + s3.getVathTelikos() + "\n" + s2.getOnoma() + " " + s2.getEpitheto() + " " + s2.getVathTelikos() + "\n" + s1.getOnoma() + " " + s1.getEpitheto() + " " + s1.getVathTelikos());
            }

        }

    }

    public static void main(String[] args) {
        /*
        Student s1 = new Student(2024,1,"Kostas","Paleologou",8,10);
        Student s2 = new Student(2024,2,"Michail","Koloniaris",9,10);
        */

        System.out.print("Give AM: ");
        int aM1 = UserInput.getInteger();
        System.out.print("Give apousies: ");
        int apouseis1 = UserInput.getInteger();
        System.out.print("Give first name: ");
        String name1 = UserInput.getString();
        System.out.print("Give last name: ");
        String surname1 = UserInput.getString();
        System.out.print("Give Vathmo Ergasiriou: ");
        double vathErg1 = UserInput.getDouble();
        System.out.print("Give Vathmo Theorias: ");
        double vathThe1 = UserInput.getDouble();
        Student s1 = new Student(aM1,apouseis1,name1,surname1,vathErg1,vathThe1);

        System.out.print("Give AM: ");
        int aM2 = UserInput.getInteger();
        System.out.print("Give apousies: ");
        int apouseis2 = UserInput.getInteger();
        System.out.print("Give first name: ");
        String name2 = UserInput.getString();
        System.out.print("Give last name: ");
        String surname2 = UserInput.getString();
        System.out.print("Give Vathmo Ergasiriou: ");
        double vathErg2 = UserInput.getDouble();
        System.out.print("Give Vathmo Theorias: ");
        double vathThe2 = UserInput.getDouble();
        Student s2 = new Student(aM2,apouseis2,name2,surname2,vathErg2,vathThe2);



        s1.setVathTelikos(s1.computeFinal());
        s2.setVathTelikos(s2.computeFinal());
        System.out.println(s1.toString());
        System.out.println(s2.toString());
        Student s3 = new Student(2024,1,"Mpamphs","Mparmajizoglou",5,7);
        s3.setVathTelikos(s3.computeFinal());
        compareThreeStudentMarks(s1, s2, s3);
    }
}
