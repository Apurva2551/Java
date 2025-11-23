package Arrays.TwoDimensions;

public class IntArrayTwoD1 {
    public static void main(String[] args) {
        int[][] a = new int[4][3];

        a[0][0] = 65;
        a[0][1] = 75;
        a[0][2] = 85;

        a[1][0] = 55;
        a[1][1] = 45;
        a[1][2] = 35;

        a[2][0] = 5;
        a[2][1] = 15;
        a[2][2] = 25;

        a[3][0] = 95;
        a[3][1] = 105;
        a[3][2] = 115;

        int rows = a.length;
        int col = a[0].length;

        for(int i = 0; i < rows; i++)
        {
            for(int j =0; j < col; j++)
            {
                System.out.print(a[i][j]+"\t");
            }
           System.out.println();
        }




    }
}
