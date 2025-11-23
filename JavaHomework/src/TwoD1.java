public class TwoD1 {

    public static void main(String[] args) {

        String[][] ab = new String[4][3];
        ab[0][0] = "Abhi";
        ab[0][1] = "Aditya";
        ab[0][2] = "Ritvik";
        ab[1][0] = "Sneha";
        ab[1][1] = "Sandeep";
        ab[1][2] = "Tarun";
        ab[2][0] = "Vasu";
        ab[2][1] = "Manisha";
        ab[2][2] = "Raghul";
        ab[3][0] = "Pallu";
        ab[3][1] = "Ankit";
        ab[3][2] = "Karina";

        int rows = ab.length;
        int col = ab[0].length;

        for(int i = 0; i < rows; i++ )
        {

            for(int j = 0; j < col; j++)
            {
                System.out.print(ab[i][j] +"\t");
            }
            System.out.println();

        }

    }
}
