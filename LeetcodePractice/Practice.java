public class solution{
    public String ReverseWords(String s){
        String []words = s.strim().split("\\+");
        StringBuilder sb = new StringBuilder();

        for(int i=words.length-1; i>=0; i--){
            sb.append(words[i]);
            if (i!=0) sb.append("");
        }
        retun sb.toString();
    }
    public static void main(String []args){
        ReverseWords rw = new ReverseWords();
        System.out.println(rw.reversewords("The sky is blue"));
    }
}