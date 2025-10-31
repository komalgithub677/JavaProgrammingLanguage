class solution{
    public Strings gcdOfStrings(Str1 ,Str2){
        if(!(Str1+Str2).equals(Str2+Str1)){
            return "";
        }
        int g = gcd(Str1.length , Str2.length);

        return Str1.substring(0,g);
    }
    private int gcd(int a ,int b){
        if(b == 0) return a;
        return gcd(b , a%b);
    }
}