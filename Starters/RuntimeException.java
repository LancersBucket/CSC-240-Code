package Starters;

public class RuntimeException {
    public static int arrOOB() {
        int[] arr = {0,1,2};
        return arr[3];
    }
    public static char stringOOB() {
        String s = "the";
        return s.charAt(3);
    }
    public static void main(String[] args) {
        arrOOB();
        stringOOB();
    }
}
