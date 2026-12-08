package LeetCode;

public class LeetCode14 {
    public static void main(String[] args) {
        String str [] = {"flower","flow"};
        String op = longestCommonPrifix(str);
        System.out.println(op);
    }
    public static String longestCommonPrifix(String [] strs){
        String str = strs[0];
        String op = "";
        outerLoop:
        for(int i = 0;i<str.length();i++){
            char ch = str.charAt(i);
            for(int j = 1; j< strs.length;j++){
                if(strs[j].length()<=i) break outerLoop;
                if(strs[j].charAt(i)== ch) continue;
                else break outerLoop;
            }
            op+=ch;
        }
        return op;
    }
}
