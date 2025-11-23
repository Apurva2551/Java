package Arrays.TwoDimensions;

public class IntArrayTwoD2 {
    public static void main(String[] args) {
        int[][]a = {
                {65,75,85},
                {55,45,35},
                {5,15,25},
                {95,105,115}
        };

        int rows = a.length;
        int col = a[0].length;
        for(int i = 0; i < rows; i++)
        {
           for(int j = 0; j < col; j++)
           {
               System.out.print(a[i][j]+"\t");
           }
            System.out.println();
        }
    }
}
