public class SubStringPattern5 {
    public static void main(String[] args) {
        String sentence = "Java is fun";
        String[] words = sentence.split(" "); // splits into ["Java", "is", "fun"]

        for (int i = words.length - 1 ; i >=0; i--) {
            // reverse each word here
            System.out.println(sentence.charAt(i));
        }
    }
}
