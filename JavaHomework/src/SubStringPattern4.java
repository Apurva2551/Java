public class SubStringPattern4 {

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

                System.out.println((i+1) + ") "  +students[i][0] +" lives in " +students[i][1] +".");


            }

        }
    }

