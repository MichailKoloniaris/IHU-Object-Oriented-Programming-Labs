public class Outer {
    private String inString = "Outer inString";
    private String outString = "Outer outString";

    public interface Printable {
        public void print();
    }

    public class Inner {
        private String inString = "Inner inString";
        public String getInString() { return this.inString; }
        public String getOutString() { return outString; }
    }

    public static class StaticMan {
        public void method1() {}
        void method2() {}
        private void method3() {}
        protected void method4() {}
        // Q4: the original version did not compile. StaticMan is static, so it is not
        // linked to an Outer object and cannot read the instance field outString.
        // Q5: commenting out the assignment makes it return "".
        public String getOutString() {
            String result = "";
            // result = outString;
            return result;
        }
    }

    // Q6: inner (non-static) class, so it can use the fields of Outer directly
    class ConInner {
        public void method() {
            System.out.println( "ConInner: " + outString );
            System.out.println( "ConInner: " + inString );
        }
    }

    public Outer() {
        // Q7: expected output:
        //   ConInner: Outer outString
        //   ConInner: Outer inString
        // ConInner could also be declared as a local class inside this constructor,
        // but not inside main: main is static, so there is no Outer object whose
        // outString and inString it could use.
        ConInner ci = new ConInner();
        ci.method();

        // Q8: anonymous class that implements Printable
        Printable p = new Printable() {
            @Override
            public void print() {
                System.out.println("Michail Koloniaris");
            }
        };
        p.print();
    }

    public static void main(String[] args) {
        Outer out = new Outer();
        Outer.Inner inn = out.new Inner();

        // Expected: "Inner inString" and "Outer outString"
        System.out.println("inn.getInString(): " + inn.getInString());
        System.out.println("inn.getOutString(): " + inn.getOutString());

        // Q3: all four compile here. main is inside Outer, and Java allows access to
        // private members of nested classes from anywhere inside the same top-level class.
        // From a different class, method3() (private) would not compile, and method2()
        // and method4() would only work from the same package or a subclass.
        StaticMan sm = new StaticMan();
        sm.method1();
        sm.method2();
        sm.method3();
        sm.method4();
        System.out.println("sm.getOutString(): \"" + sm.getOutString() + "\"");
    }
}
