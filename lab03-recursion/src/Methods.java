public class Methods {
    public static int paragontiko(int N) {
        if (N <= 0) {
            return 1;
        } else {
            return N * paragontiko(N - 1);
        }
    }

    public static int fibonacci(int N) {
        if (N == 1 || N == 2) {
            return 1;
        } else {
            return fibonacci(N - 1) + fibonacci(N - 2);
        }
    }

    public static int firstNumber(int num,int div) {
        if (div == 2 && num % 2 != 0) {
            System.out.println("Einai protos");
            return num;
        }
        if (num % div != 0) {
            return firstNumber(num, div-1);
        }
        System.out.println("Den einai protos");
        return 0;
    }

    public static void anoi(int disks, int start, int end, int helper) {
        if (disks == 2) {
            System.out.println("disks: " + disks + " " + start + "->" + end);
            System.out.println("disks: " + disks + " " + start + "->" + helper);
            System.out.println("disks: " + disks + " " + end + "->" + helper);
            return;
        }

        anoi(disks - 1, start, helper, end);
        System.out.println("disks: " + disks + " " + start + "->" + end);
        anoi(disks - 1, helper, end, start);
    }
}
