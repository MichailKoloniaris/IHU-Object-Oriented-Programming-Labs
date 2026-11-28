package Traffic;

public class Network {
    private String description;

    public Network() {
        description = "This is a Traffic Network";
        System.out.println(description);
    }

    @Override
    public String toString() {
        return "This network is used by vehicles";
    }
}
