package Computer;

public class Network {
    private String description;

    public Network() {
        description = "This is a Data Network";
        System.out.println(description);
    }

    @Override
    public String toString() {
        return "This network carries bits and bytes";
    }
}
