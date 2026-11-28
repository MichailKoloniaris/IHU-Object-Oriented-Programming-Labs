public class Vehicle {
    private String idioktitis;
    private String arKykloforias;
    private int etosKat;
    private SystimaDieythynsis sysdief;   // composition: the vehicle "has a" steering system
    private Mihani eng;                   // composition: the vehicle "has an" engine

    // Owner and plate number are given later via the setters
    public Vehicle(int etosKat, SystimaDieythynsis sysdief, Mihani eng) {
        this.etosKat = etosKat;
        this.sysdief = sysdief;
        this.eng = eng;
    }

    // Each driver action calls the steering system and the engine
    public void vazeiEmpros() {
        sysdief.vazeiEmpros();
        eng.leitourgia();
    }

    public void striveiAristera() {
        sysdief.striveiAristera();
        eng.kinisi();
    }

    public void striveiDexia() {
        sysdief.striveiDexia();
        eng.kinisi();
    }

    public void svynei() {
        sysdief.svynei();
        eng.svysimo();
    }

    public String getIdioktitis() {
        return idioktitis;
    }

    public void setIdioktitis(String idioktitis) {
        this.idioktitis = idioktitis;
    }

    public String getArKykloforias() {
        return arKykloforias;
    }

    public void setArKykloforias(String arKykloforias) {
        this.arKykloforias = arKykloforias;
    }

    public int getEtosKat() {
        return etosKat;
    }

    public void setEtosKat(int etosKat) {
        this.etosKat = etosKat;
    }

    public SystimaDieythynsis getSysdief() {
        return sysdief;
    }

    public void setSysdief(SystimaDieythynsis sysdief) {
        this.sysdief = sysdief;
    }

    public Mihani getEng() {
        return eng;
    }

    public void setEng(Mihani eng) {
        this.eng = eng;
    }

    @Override
    public String toString() {
        return arKykloforias + ", ιδιοκτήτης " + idioktitis + ", έτος " + etosKat + ", μηχανή " + eng;
    }
}
