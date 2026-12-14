package String.Frequency;

public class FrequencyOfchar {
    public static void main(String[] args) {
        String str =" hdfkahhidfughjbaajksb";
        byte [] arr = new byte[127];
        for(char ch : str.toCharArray()){
            arr[ch]++;
        }
        for(int i =97 ; i<= 122;i++){
            if(arr[i]!=0) System.out.println((char)i+":"+arr[i]+" ");
        }
    }
}
