package Sorting;

import java.util.Arrays;

public class MergerSort {
    public static void main(String[] args) {
    int arr[] = {0,1,9,2,8,3,7,4,6,5};
    System.out.println(Arrays.toString(arr));
    mergerSort(arr,0,arr.length-1);
    System.out.println((Arrays.toString(arr)));

    
    }
    public static void mergerSort(int [] arr, int low, int high){
    if(low < high){
    int mid = low + (high-low)/2;
    mergerSort(arr,low,mid);
    mergerSort(arr, mid+1, high);
    merge(arr,low,mid,high);
    }

    }
    public static void merge(int arr[], int low,int mid,int high){
    int leftLen = mid-low+1;
    int rightLen = high- mid;

    int left[] = new int[leftLen];
    int right[] = new int[rightLen];

    for(int i = 0; i<leftLen ;i++) left[i] = arr[low+i];
    for(int i = 0; i<rightLen;i++) right[i] = arr[mid+1+i];

    int i = 0,j = 0,k = low;

    while(i<leftLen && j < rightLen){
    if(left[i]<=right[j]){
    arr[k++] = left[i++];
    }else{
    arr[k++] = right[j++];

    }
    }

    while(i<leftLen){
    arr[k++] = left[i++];
    }
    while(j<rightLen){
    arr[k++] = right[j++];
    }
    }

}    
