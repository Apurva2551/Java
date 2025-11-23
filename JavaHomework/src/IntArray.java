public class IntArray {
    public static void main(String[] args) {
        int[] a = {47, 12, 83, 6, 59, 28, 91, 34, 75, 18};

        for(int i = 0; i<a.length; i++) {

            if (a[i] % 2 == 0)
                System.out.println("Even " + a[i]);
            else
                System.out.println("Odd " + a[i]);
        }
    }


}
