package Functions;

public class FunctionOverloading {
    //to calculate sum of two numbers
    public static int Sum(int a,int b){
        return a + b;
    }
    //to calculate sum of three numbersS
    public static int sum(int a, int b, int c){
        return a+b+c;
    }
    public static void main(String [] args){
        System.out.println (Sum(2,5));
        System.out.println(sum(5, 2, 1));
    }
    
}
