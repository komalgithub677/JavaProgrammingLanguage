public class UpdateIthBit {
    private static final char[] UpdateIthBit = null;
    public static int UdateIthBIt(int n,int i,int newbit){
        // if(newbit ==0){
        //     return ClearIthBit(n,i);
        // }
        // else{
        //     return SetIthBit(n ,i);
        // }
        n =clearithbit(n,i);
        int bitmask = newbit<<i;
        return n | bitmask;
    }
  
    public static void main(String [] args){
        System.out.println(UpdateIthBit);
    }

    
    }
    

