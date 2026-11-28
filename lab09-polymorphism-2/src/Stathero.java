public class Stathero extends Tilefono {

    public Stathero() {
        super();
    }

    public Stathero(String arithmos, int deuteroleptaProsStathera, int deuteroleptaProsKinita) {
        super(arithmos, deuteroleptaProsStathera, deuteroleptaProsKinita);
    }

    @Override
    public void dial(String prosArithmo, int diarkeia) {
        System.out.println("Κλήση από το σταθερό τηλέφωνο " + getArithmos()
                + " προς το " + typos(prosArithmo) + " με αριθμό " + prosArithmo
                + " (" + diarkeia + " δευτ.)");
        enimerosi(prosArithmo, diarkeia);
    }

    @Override
    public double cost(boolean prosKinita) {
        if (prosKinita) {
            return getDeuteroleptaProsKinita() * KOSTOS[0][1];
        }
        return getDeuteroleptaProsStathera() * KOSTOS[0][0];
    }
}
