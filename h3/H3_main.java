package h3;

public class H3_main {
    public static void main(String[] args) {

        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4};
        int[] c = {1, 3, 2};
        int[] d = {1, 2};
        int[] e = {1, 2, 3};
        int[] f = {1, 1, 2};

        System.out.println(compareArraysVal(a, e));
        System.out.println(compareArraysVal(a, c)); 
        System.out.println(compareArraysVal(a, b)); 
        System.out.println(compareArraysVal(a, d)); 
        System.out.println(compareArraysVal(a, f)); 
    }

    public static boolean compareArraysVal(int[] array1, int[] array2) {
       
        if (array1.length != array2.length) {
            return false;
        }

        int[] count1 = new int[100]; 
        int[] count2 = new int[100];

        for (int value : array1) {
            count1[value]++;
        }

        for (int value : array2) {
            count2[value]++;
        }

        for (int i = 0; i < count1.length; i++) {
            if (count1[i] != count2[i]) {
                return false; 
            }
        }

        return true; 
    }
}
