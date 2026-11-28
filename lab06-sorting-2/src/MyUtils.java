public class MyUtils {
    public static int anazitisiMeEpwnymo(Foititis p[],String name){
        int length = p.length;
        for (int i = 0; i < length; i++){
            if (p[i].getEponymo().equals(name)){
                return i;
            }
        }
        return -1;
    }
    public static int anazitisiMeArMitrwou(Foititis p[],int aM){
        int high = p.length - 1;
        int low = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (p[mid].getaM() == aM){
                return mid;
            }
            if (p[mid].getaM() < aM) {
                low = mid + 1;
            }
            else
                high = mid - 1;
        }
        return -1;

    }
    public static int anadromiAnazMeArithMitrwou(Foititis p[],int low,int high,int aM){
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        if (p[mid].getaM() == aM) {
            return mid;
        }
        if (p[mid].getaM() < aM) {
            return anadromiAnazMeArithMitrwou(p,mid + 1,high,aM);
        }
        else
            return anadromiAnazMeArithMitrwou(p,low,mid - 1,aM);

    }

    public static void insertSortAM (Foititis[] p) {
        for (int i = 1; i < p.length; i++) {
            int current = p[i].getaM();
            int position = i;
            while (position > 0 && p[position - 1].getaM() > current) {
                p[position] = p[position - 1];
                position--;
            }
        }
    }

        public static void selectSortEponymo (Foititis[] p) {
            int min;
            Foititis temp;
            for (int i = 0; i < p.length-1; i++){
                min=i;
                for (int k=i+1; k<p.length; k++){
                    int compare = p[k].getEponymo().compareTo(p[min].getEponymo());
                    if (compare < 0) {
                        min = k;
                    }
                    temp = p[min];
                    p[min] = p[i];
                    p[i] = temp;
                }
            }

        }
    public static void bubbleSortEE (Foititis[] p) {
        int i, j;
        Foititis temp;
        boolean flag;
        for (i=1; i < p.length; i++) {
            flag=true;
            for (j=0; j < p.length-i; j++)
                if (p[j].getEtos() > p[j+1].getEtos()) {
                    temp=p[j];
                    p[j]= p[j+1];
                    p[j+1]= temp;
                    flag=false;
                }
            if (flag) return;
        }
    }

    // Quick sort by AM (aM)
    public static void quickSortAM(Foititis[] p) {
        quickSortAM(p, 0, p.length - 1);
    }

    private static void quickSortAM(Foititis[] p, int low, int high) {
        if (low < high) {
            int pi = partitionAM(p, low, high);
            quickSortAM(p, low, pi - 1);
            quickSortAM(p, pi + 1, high);
        }
    }

    // Uses the last element as pivot; smaller AMs go to its left
    private static int partitionAM(Foititis[] p, int low, int high) {
        int pivot = p[high].getaM();
        int i = low - 1;
        Foititis temp;
        for (int j = low; j < high; j++) {
            if (p[j].getaM() < pivot) {
                i++;
                temp = p[i];
                p[i] = p[j];
                p[j] = temp;
            }
        }
        temp = p[i + 1];
        p[i + 1] = p[high];
        p[high] = temp;
        return i + 1;
    }

    // Merge sort by surname (eponymo)
    public static void mergeSortEponymo(Foititis[] p) {
        if (p.length < 2) {
            return;
        }
        int mid = p.length / 2;
        Foititis[] left = new Foititis[mid];
        Foititis[] right = new Foititis[p.length - mid];
        for (int i = 0; i < mid; i++) {
            left[i] = p[i];
        }
        for (int i = mid; i < p.length; i++) {
            right[i - mid] = p[i];
        }
        mergeSortEponymo(left);
        mergeSortEponymo(right);
        merge(p, left, right);
    }

    private static void merge(Foititis[] p, Foititis[] left, Foititis[] right) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i].getEponymo().compareTo(right[j].getEponymo()) <= 0) {
                p[k++] = left[i++];
            } else {
                p[k++] = right[j++];
            }
        }
        while (i < left.length) {
            p[k++] = left[i++];
        }
        while (j < right.length) {
            p[k++] = right[j++];
        }
    }

}
