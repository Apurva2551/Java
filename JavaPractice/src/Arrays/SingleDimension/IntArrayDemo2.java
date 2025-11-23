package Arrays.SingleDimension;

public class IntArrayDemo2 {
    public static void main(String[] args) {
        int[] a = {23,13,26,53,19};
        System.out.println("Below is the array \n");
        for(int i = 0 ; i<a.length; i++)
        {
            System.out.println(a[i]);
        }
        System.out.println("\nBelow is the array using for each loop..");
        for(int x : a)
        {
            System.out.println(x);
        }


    }
}
