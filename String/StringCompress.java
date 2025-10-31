package String;

public class StringCompress {
    public static String Stringcompress(String str){
        String newstr = "";
        //aaabc
        for(int i=0; i<str.length(); i++){
            Integer count =1;
            while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)){
                count++;
                i++;
            }
        newstr += str.charAt(i);
        if(count>1){
            newstr += count.toString();
        }
    }
    return newstr;

    }
    public static void main(String args []){
        String str ="aaaabbbbccccddd";
        System.out.println(Stringcompress(str));
    }
    
}
