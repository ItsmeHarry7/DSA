package Arrays.Task1;

import java.util.Arrays;

public class SumOfDigits {
   public static void main(String[] args) {
    int [] arr = new int[10];
    int sum = 0;
    for(int i = 0; i<arr.length;i++){
      arr[i] = (int)(Math.random()*10);
    }
    for(int ele:arr) sum+=ele;
    System.out.println(Arrays.toString(arr));
    System.out.println(sum);
   }
}
