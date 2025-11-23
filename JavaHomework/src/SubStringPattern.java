public class SubStringPattern {
    public static void main(String[] args) {
        String str = "AMOL";
        System.out.println(str);
        System.out.println(str.substring(1,4)+str.charAt(0));
        System.out.println(str.substring(2,4)+str.substring(0,2));
        System.out.println(str.charAt(3)+str.substring(0,3));

    }
}

