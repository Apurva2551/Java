public class SubStringPattern1 {

    public static void main(String[] args) {
        String str = "AMOL";

        int row = str.length();
        for(int i = 0; i < row; i++)
            System.out.println(str.substring(i)+str.substring(0,i));
            // i =0 (str.substring(0)+str.substring(0,0))  AMOL
            // i =1 (str.substring(1)+str.substring(0,1))  MOL +  A
            // i =2 (str.substring(2)+str.substring(0,2))  OL + AM
            // i =3 (str.substring(3)+str.substring(0,3))  L + AMO

    }

}
