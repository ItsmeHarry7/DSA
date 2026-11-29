package Arrays.Task1;

import java.util.Arrays;

public class SecondSmallestEleUnsorted {
    public static void main(String[] args) {
        int [] arr = new int[10];
        for(int i = 0;i<arr.length;i++){
            arr[i] = (int)(Math.random()*100);
        }
        System.out.println(Arrays.toString(arr));
        int smallest1 = Integer.MAX_VALUE,smallest2 = smallest1;
        for(int ele : arr){
            if(ele < smallest1){
                smallest2 = smallest1;
                smallest1 = ele;
            }else if (ele < smallest2 && smallest2 != ele){
                smallest2 = ele;
            }
        }
        System.out.println(smallest1);
        System.err.println(smallest2);
   }
}
