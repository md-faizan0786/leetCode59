public class Solution59 {
    public boolean isPalindome(String s) {
        if(s.length()==1) {
            return true;
        }

        StringBuilder sb = new StringBuilder("");

        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);

            if(ch>='a' && ch<='z') {
                sb.append(ch);
            } else if(ch>='A' && ch<='Z') {
                ch = (char)(ch-'A'+'a');
                sb.append(ch);
            } else if(ch>='0' && ch<='9') {
                sb.append(ch);
            }
        }

        int start = 0;
        int end = sb.length()-1;

        while(start<end) {
            int sChar = sb.charAt(start);
            int eChar = sb.charAt(end);

            if(sChar != eChar) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static void main(String[] args) {
        Solution59 sol = new Solution59();
        String s = "A man, a plan, a canal: Panama";
        System.out.println(sol.isPalindome(s));
    }
}
