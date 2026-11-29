package Arrays.Task3;

import java.util.Arrays;

public class TreadingZeroMix {
    public static void main(String[] args) {
        int [] arr = {12,0,31,0,0,43,5,0,65,0,34,0};
        int i = 0 ;
        int j = arr.length-1;
        while(i < j){
            if(arr[i] == 0){
                if(arr[j] != 0){
                    int temp = arr[i];
                    arr[ i] = arr[j];
                    arr[j] = temp;
                }else{
                    j--;
                    continue;
                }

            }
            i++;
        }

        System.out.println(Arrays.toString(arr));
    }
}
