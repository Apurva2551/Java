public class TwoD {

    public static void main(String[] args) {

        String [][] ab = {
                {"Abhi","Aditya","Ritvik"},
                {"Sneha","Sandeep","Tarun"},
                {"Vasu","Manisha","Raghul"},
                {"Pallu","Ankita","Karina"},
        };


            int row = ab.length;
            int col = ab[0].length;

            for(int i =0; i < row ; i++)
            {

                for(int j =0 ; j < col ; j++)
                {
                    System.out.print(ab[i][j]+"\t");
                }
                System.out.println();
            }


    }
}
