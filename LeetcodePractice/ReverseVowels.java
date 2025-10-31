class solution{
    public String reverseVowels(String s){
        String vowels = "aeioueAEIOUE";

        char[] chars =s.toCharArray();
        int left=0 ,right=s.length();

        while(left<right){
            while(letft<right && vowels.indexOf(char[left]== -1))
            {
                left++;
            }
            while(letft<right && vowels.indexOf(char[right]== -1))
            {
                right--;
            }

            char temp =chars[left];
            chars[left] =chars[right];
            chars[right] =temp;

            left++;
            right--;
        }
        retun new String(chars);
    }
}