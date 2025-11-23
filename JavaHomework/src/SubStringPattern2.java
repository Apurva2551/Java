public class SubStringPattern2 {

    public static void main(String[] args) {
        String str = "HELLO";
        int rows = str.length();


                for(int i = rows - 1 ; i >= 0; i--)
                {
                    System.out.println(str.substring(i)+ str.substring(0,i));
                    // i =4 (str.substring(4)+str.substring(0,4))  O HELL
                    // i =3 (str.substring(3)+str.substring(0,3))  LO HEL
                    // i =2 (str.substring(2)+str.substring(0,2))  LLO HE
                    // i =1 (str.substring(1)+str.substring(0,1))  ELLO H
                    // i =0 (str.substring(0)+str.substring(0,0))  HELLO

                }
    }
}
