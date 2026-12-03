package Arrays.Task2;

import java.util.Arrays;

public class Distinictelements {
    public static void main(String[] args) {
 int arr[] = { 1, 3, 2, 2,5, 6, 7, 3, 2, 4, 5, 7, 6, 2, 3, 9, 2 };
        System.out.println(Arrays.toString(arr));
        distinctElement(arr);


}
public static void distinctElement(int [] arr){
    boolean [] trace = new boolean[arr.length];
    for(int i = 0; i<arr.length;i++){
        if(trace[i])continue;
        for(int j = i+1;j<arr.length;j++){
            if(arr[i] == arr[j]){
                trace[j] = true;
            }
        }
        System.out.println(arr[i]);
         
    }
}
}
