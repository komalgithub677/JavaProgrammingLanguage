public class StringReverseWords {
    public static String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");// uese regular expression here
        StringBuilder reversed = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i != 0) {
                reversed.append(" ");
            }
        }
        return reversed.toString();
    }

    public static void main(String[] args) {
        String input = "  the sky   is blue  ";
        String output = reverseWords(input);
        System.out.println(output); // Output: "blue is sky the"
    }
}