public abstract class Tilefono {
    // Cost per second: [from][to], 0 = landline, 1 = mobile
    protected static final double[][] KOSTOS = {
            {0.02, 0.05},   // from landline: to landline, to mobile
            {0.06, 0.07}    // from mobile:   to landline, to mobile
    };

    private String arithmos;
    private int deuteroleptaProsStathera;
    private int deuteroleptaProsKinita;

    public Tilefono() {
        this("0000000000", 0, 0);
    }

    public Tilefono(String arithmos, int deuteroleptaProsStathera, int deuteroleptaProsKinita) {
        this.arithmos = arithmos;
        this.deuteroleptaProsStathera = deuteroleptaProsStathera;
        this.deuteroleptaProsKinita = deuteroleptaProsKinita;
    }

    // Call the given number, with a random duration in seconds
    public abstract void dial(String prosArithmo, int diarkeia);

    // Cost of calls to mobiles (prosKinita = true) or to landlines (false)
    public abstract double cost(boolean prosKinita);

    public double synolikoKostos() {
        return cost(false) + cost(true);
    }

    public int synolikaDeuterolepta() {
        return deuteroleptaProsStathera + deuteroleptaProsKinita;
    }

    public static boolean einaiKinito(String arithmos) {
        return arithmos.charAt(0) == '6';
    }

    public static String typos(String arithmos) {
        return einaiKinito(arithmos) ? "κινητό" : "σταθερό";
    }

    // Adds the duration to the right counter, depending on the destination number
    protected void enimerosi(String prosArithmo, int diarkeia) {
        if (einaiKinito(prosArithmo)) {
            deuteroleptaProsKinita += diarkeia;
        } else {
            deuteroleptaProsStathera += diarkeia;
        }
    }

    public String getArithmos() {
        return arithmos;
    }

    public void setArithmos(String arithmos) {
        this.arithmos = arithmos;
    }

    public int getDeuteroleptaProsStathera() {
        return deuteroleptaProsStathera;
    }

    public void setDeuteroleptaProsStathera(int deuteroleptaProsStathera) {
        this.deuteroleptaProsStathera = deuteroleptaProsStathera;
    }

    public int getDeuteroleptaProsKinita() {
        return deuteroleptaProsKinita;
    }

    public void setDeuteroleptaProsKinita(int deuteroleptaProsKinita) {
        this.deuteroleptaProsKinita = deuteroleptaProsKinita;
    }
}
