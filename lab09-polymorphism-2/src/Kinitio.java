public class Kinitio extends Tilefono {

    public Kinitio() {
        super();
    }

    public Kinitio(String arithmos, int deuteroleptaProsStathera, int deuteroleptaProsKinita) {
        super(arithmos, deuteroleptaProsStathera, deuteroleptaProsKinita);
    }

    @Override
    public void dial(String prosArithmo, int diarkeia) {
        System.out.println("Κλήση από το κινητό τηλέφωνο " + getArithmos()
                + " προς το " + typos(prosArithmo) + " με αριθμό " + prosArithmo
                + " (" + diarkeia + " δευτ.)");
        enimerosi(prosArithmo, diarkeia);
    }

    @Override
    public double cost(boolean prosKinita) {
        if (prosKinita) {
            return getDeuteroleptaProsKinita() * KOSTOS[1][1];
        }
        return getDeuteroleptaProsStathera() * KOSTOS[1][0];
    }
}
