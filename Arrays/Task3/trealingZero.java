package Arrays.Task3;

import java.util.Arrays;

public class trealingZero {
    public static void main(String[] args) {
        // int[] arr = { 1, 0, 0, 1, 0, 0, 1, 1, 0, 1, 0, 1 };
        int[] arr = { 1, 0, 0, 1, 0, 1, 1, 0, 0 };
        int i = 0, j = 0;
        while (i < arr.length) {
            if (arr[i] == 0) {
                arr[i] = 1;
                j++;
            }
            i++;
        }
        j--;
        while (j < arr.length) {
            arr[j++] = 0;
        }
        // alterantive sol
        // for (int p = arr.length - j; p < arr.length; p++) {
        // arr[p] = 0;
        // }
        System.out.println(Arrays.toString(arr));
    }
}
