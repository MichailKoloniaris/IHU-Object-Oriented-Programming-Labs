public class Main {

    // Returns the position of the largest element
    public static int findMax(int m[]) {
        int pos = 0;
        for (int i = 1; i < m.length; i++) {
            if (m[i] > m[pos]) {
                pos = i;
            }
        }
        return pos;
    }

    public static double findAvg(int m[]) {
        int sum = 0;
        for (int i = 0; i < m.length; i++) {
            sum += m[i];
        }
        return sum / (double) m.length;
    }

    public static void display(int m[]) {
        System.out.print("m[] = ");
        for (int i = 0; i < m.length; i++) {
            System.out.print(m[i] + " ");
        }
        System.out.println();
    }

    public static void swap(int m[], int i, int j) {
        int temp = m[i];
        m[i] = m[j];
        m[j] = temp;
    }

    public static void main(String[] args) {
        System.out.println("Give size of array: ");
        int N = UserInput.getInteger();
        while (N <= 0) {
            System.out.println("Size must be a positive integer. Give size of array: ");
            N = UserInput.getInteger();
        }

        int m[] = new int[N];
        for (int i = 0; i < N; i++) {
            System.out.println("Give data for m[" + i + "]: ");
            m[i] = UserInput.getInteger();
        }

        display(m);
        int maxPos = findMax(m);
        System.out.println("Max element: m[" + maxPos + "] = " + m[maxPos]);
        System.out.println("Average: " + findAvg(m));

        if (N >= 2) {
            System.out.println("Give position i to swap: ");
            int i = UserInput.getInteger();
            System.out.println("Give position j to swap: ");
            int j = UserInput.getInteger();
            if (i >= 0 && i < N && j >= 0 && j < N) {
                swap(m, i, j);
                display(m);
            } else {
                System.out.println("Invalid positions.");
            }
        }
    }
}
