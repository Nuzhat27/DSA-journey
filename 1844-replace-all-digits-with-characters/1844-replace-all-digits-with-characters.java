class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder st = new StringBuilder();
        st.append(s.charAt(0));
        for(int i = 1; i < n ; i ++){
            if(i % 2 != 0){
                int num = s.charAt(i) - '0';
                char c = shift(s.charAt(i-1) , num);
                st.append(c);
            }
            else st.append(s.charAt(i));
            
        }
        return st.toString();

    }
    private char shift(char c, int x){
        int a = (int)c;
        int d = a + x;
        return (char)d;
    }
}