package h2;

public class H2_main {
    public static void main(String[] args) {

        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4};
        int[] c = {1, 3, 2};
        int[] d = {1, 2};
        int[] e = {1, 2, 3};

        System.out.println(compareArrays(a, e)); 
        System.out.println(compareArrays(e, a)); 
        System.out.println(compareArrays(a, b)); 
        System.out.println(compareArrays(a, c)); 
        System.out.println(compareArrays(a, d)); 
    }

    public static boolean compareArrays(int[] array1, int[] array2) {

        if (array1.length != array2.length) {
            return false;
        }

        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                return false; 
            }
        }
        return true;
    }
}
