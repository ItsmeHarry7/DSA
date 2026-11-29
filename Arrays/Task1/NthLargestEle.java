package Arrays.Task1;

import java.util.Arrays;

public class NthLargestEle {
    public static void main(String[] args) {
        int [] arr=new int[10];
        for(int i = 0;i<arr.length;i++){
            arr[i]= (int)(Math.random()*100);
        }
        System.out.println(Arrays.toString(arr));
        int nth = 6;
        Arrays.sort(arr);
          System.out.println(Arrays.toString(arr));
        // int largest1 = Integer.MIN_VALUE,largestNth = largest1;
        // int count = 0;
        // for(int i = arr.length-1 ;i > nth;i--){
        //     if(largest1 != nth){
        //         largestNth = arr[nth];
        //         count++;
        //     }if(nth == count){
        //         break;
        //     }
        // }
        // System.out.println(largestNth);
        int currtMax = arr.length-1, count = 1; 
        for(int i = arr.length-2 ; i >= 0;i++ ){
            if(arr[i] != currtMax){
                count++;
                // currtMax[i] = 
            }

        }
    }
}
