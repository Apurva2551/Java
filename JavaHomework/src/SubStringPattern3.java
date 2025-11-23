public class SubStringPattern3 {

    public static void main(String[] args) {
        String[][] students = {
                {"Amit", "Pune"},
                {"Neha", "Mumbai"},
                {"Rohit", "Delhi"},
                {"Kiran", "Nagpur"}
        };
            int rows = students.length;
            int col = students[0].length;

                for(int i = 0; i < rows; i++)
                {
                    for(int j =0; j < col; j++)

                    {

                       System.out.print(students[i][j] +"\t");


                    }

                    System.out.println();
                }
    }
}
