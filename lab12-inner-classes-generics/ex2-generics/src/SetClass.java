public class SetClass<T> {
    private T[] pinakas;

    @SuppressWarnings("unchecked")
    public SetClass(int N) {
        // A generic array cannot be created directly (new T[N]), so an Object[] is cast
        pinakas = (T[]) new Object[N];
    }

    // Inserts the element in the first empty position
    public void insert(T elem) throws ArrayOverflow {
        for (int i = 0; i < pinakas.length; i++) {
            if (pinakas[i] == null) {
                pinakas[i] = elem;
                return;
            }
        }
        throw new ArrayOverflow();
    }

    // Deletes the first element that is equal to elem
    public void delete(T elem) {
        int pos = find(elem);
        if (pos != -1) {
            pinakas[pos] = null;
        }
    }

    // Position of the first element equal to elem, or -1
    public int find(T elem) {
        for (int i = 0; i < pinakas.length; i++) {
            if (pinakas[i] != null && pinakas[i].equals(elem)) {
                return i;
            }
        }
        return -1;
    }

    // Two sets are equal when they hold the same number of equal elements in the same
    // order. Empty positions in between are skipped.
    // "instanceof T" cannot be used here: generic types are erased at compile time,
    // so at runtime the JVM does not know what T is. We can only check SetClass<?>.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SetClass<?>)) return false;
        SetClass<?> other = (SetClass<?>) o;

        int i = 0, j = 0;
        while (true) {
            while (i < pinakas.length && pinakas[i] == null) i++;
            while (j < other.pinakas.length && other.pinakas[j] == null) j++;
            if (i == pinakas.length || j == other.pinakas.length) {
                return i == pinakas.length && j == other.pinakas.length;
            }
            if (!pinakas[i].equals(other.pinakas[j])) {
                return false;
            }
            i++;
            j++;
        }
    }

    @Override
    public int hashCode() {
        int h = 0;
        for (int i = 0; i < pinakas.length; i++) {
            if (pinakas[i] != null) h = 31 * h + pinakas[i].hashCode();
        }
        return h;
    }

    @Override
    public String toString() {
        String s = "[";
        for (int i = 0; i < pinakas.length; i++) {
            s += (i > 0 ? ", " : "") + pinakas[i];
        }
        return s + "]";
    }
}
