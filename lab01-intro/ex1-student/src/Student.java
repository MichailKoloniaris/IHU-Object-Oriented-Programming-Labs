public class Student {
    private int aM, apousies;
    private String onoma, epitheto;
    private double vathErg , vathThe, vathTelikos;

    public Student(int aM, int apousies, String onoma, String epitheto, double vathErg, double vathThe) {
        this.aM = aM;
        this.apousies = apousies;
        this.onoma = onoma;
        this.epitheto = epitheto;
        this.vathErg = vathErg;
        this.vathThe = vathThe;
    }

    public int getaM() {
        return aM;
    }

    public int getApousies() {
        return apousies;
    }

    public String getOnoma() {
        return onoma;
    }

    public String getEpitheto() {
        return epitheto;
    }

    public double getVathErg() {
        return vathErg;
    }

    public double getVathThe() {
        return vathThe;
    }

    public void setaM(int aM) {
        this.aM = aM;
    }

    public void setApousies(int apousies) {
        this.apousies = apousies;
    }

    public void setOnoma(String onoma) {
        this.onoma = onoma;
    }

    public void setEpitheto(String epitheto) {
        this.epitheto = epitheto;
    }

    public void setVathErg(double vathErg) {
        this.vathErg = vathErg;
    }

    public void setVathThe(double vathThe) {
        this.vathThe = vathThe;
    }

    public double getVathTelikos() {
        return vathTelikos;
    }

    public void setVathTelikos(double vathTelikos) {
        this.vathTelikos = vathTelikos;
    }

    @Override
    public String toString() {
        return "Student{" +
                "aM=" + aM +
                ", apousies=" + apousies +
                ", onoma='" + onoma + '\'' +
                ", epitheto='" + epitheto + '\'' +
                ", vathErg=" + vathErg +
                ", vathThe=" + vathThe +
                ", vathTelikos=" + vathTelikos +
                '}';
    }

    public double computeFinal(){
        return (this.vathErg * 0.30) + (this.vathThe * 0.70);
    }
}
