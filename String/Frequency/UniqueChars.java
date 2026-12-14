package String.Frequency;

public class UniqueChars {
    public static void main(String[] args) {
        String str = "hippopoatomuss";
        byte [] arr  = new byte[127];
        for(char ch : str.toCharArray() ){
            arr[ch]++;
        }
        for(int i = 97; i<122;i++ ){
            if(arr[i]==1) System.out.print((char)i+" ");
        }
    }
}
