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

}
