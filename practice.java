import java.util.*;

public class practice {
    public static int LinearSearch (int numbers[] , int key){
        for(int i=0; i<numbers.length; i++){
            if(numbers[i] == key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
      int numbers[] = {2,4,5,6,8,10};
      int key = 8;
       int index = LinearSearch(numbers ,key);
       if(index == -1){
        System.out.println("Element no found");
       }
       else{
        System.out.println("Element found at index" + index );
       }
    }
}
