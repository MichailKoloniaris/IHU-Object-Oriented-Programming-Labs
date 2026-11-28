// Both packages have a class named Network, so they cannot both be imported.
// The full package name is used instead.
// Compile from the src folder with:
//   javac Computer/Network.java
//   javac Traffic/Network.java
//   javac TestNetwork.java
public class TestNetwork {
    public static void main(String[] args) {
        Computer.Network net1 = new Computer.Network();
        Traffic.Network net2 = new Traffic.Network();

        System.out.println(net1.toString());
        System.out.println(net2.toString());
    }
}
