public class TestSetClass {
    public static void main(String[] args) {
        SetClass<String> lekseis = new SetClass<>(5);
        SetClass<Integer> arithmoi = new SetClass<>(5);

        try {
            lekseis.insert("Java");
            lekseis.insert("C");
            lekseis.insert("Python");
            arithmoi.insert(10);
            arithmoi.insert(20);
            arithmoi.insert(30);
        } catch (ArrayOverflow e) {
            System.out.println(e.getMessage());
        }

        // An Integer cannot be inserted in the String set: the line below gives a
        // compile error (incompatible types: int cannot be converted to String),
        // because the compiler checks the type parameter.
        // lekseis.insert(5);

        System.out.println("lekseis: " + lekseis);
        System.out.println("arithmoi: " + arithmoi);
        System.out.println("find(\"Python\"): " + lekseis.find("Python"));
        System.out.println("find(20): " + arithmoi.find(20));

        lekseis.delete("C");
        System.out.println("after delete(\"C\"): " + lekseis);

        // Fill the array to trigger ArrayOverflow
        try {
            for (int i = 0; i < 10; i++) {
                arithmoi.insert(i);
            }
        } catch (ArrayOverflow e) {
            System.out.println("ArrayOverflow: " + e.getMessage());
        }
        System.out.println("arithmoi: " + arithmoi);

        // equals ignores empty positions
        SetClass<String> alles = new SetClass<>(3);
        try {
            alles.insert("Java");
            alles.insert("Python");
        } catch (ArrayOverflow e) {
            System.out.println(e.getMessage());
        }
        System.out.println("lekseis: " + lekseis + ", alles: " + alles);
        System.out.println("lekseis.equals(alles): " + lekseis.equals(alles));
        alles.delete("Python");
        System.out.println("after alles.delete(\"Python\"): " + lekseis.equals(alles));
    }
}
