package String;

import java.util.*;

public class StringToUppercase {
    public static  String ToUppercase(String str []){
        StringBuilder sb = new StringBuilder();

        char ch = Character.toUppercase(str.charAt(0));
        sb.append(ch);

        for(int i=1; i<str.length(); i++ ){
            if(str.charAt(i) == ' ' && i<str.length()-1){
                sb.append(str.charAt(i));
                i++;
            }
            else{
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }
    public static void main(String []args){
        String str = "hi i am shradhha";
        System.out.println(ToUppercase(str));
    }
    
}
