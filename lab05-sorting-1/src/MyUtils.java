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

}
