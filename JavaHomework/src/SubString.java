public class SubString {
    public static void main(String[] args) {
        String str1 = "this is a java";    // find character at index 3 & length
        String str2 = "hi i am here";      // find character at index 2 & length
        String str3 = "where are you";     // find character at index 0 & length
        String str4 = "this is a demo";    // find character at index 5 & length
        String str5 = "core java";         // find character at index 6 & length

        System.out.println("Char of str1 at index 3 \n"+str1.charAt(3));
        System.out.println("Length of str1 is "+str1.length()+"\n");
        System.out.println("Char of str2 at index 2 \n"+str2.charAt(2));
        System.out.println("Length of str2 is "+str2.length()+"\n");
        System.out.println("Char of str3 at index 0 \n"+str3.charAt(0));
        System.out.println("Length of str3 is "+str3.length()+"\n");
        System.out.println("Char of str4 at index 5 \n"+str4.charAt(5));
        System.out.println("Length of str4 is "+str4.length()+"\n");
        System.out.println("Char of str5 at index 5 \n"+str5.charAt(6));
        System.out.println("Length of str5 is "+str5.length()+"\n");

    }
}
