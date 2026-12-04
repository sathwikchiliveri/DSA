package SortingAlgo;

import java.util.Arrays;

public class bubblesort {
    public static void main(String[] args) {
           int arr[]={12,56,23,7,2};
           int n=arr.length;
           for(int j=n-1;j>=1;j--){
           for(int i=0;i<=j-1;i++){
               if(arr[i]>arr[i+1]){
                   int temp=arr[i];
                   arr[i]=arr[i+1];
                   arr[i+1]=temp;
               }
                    System.out.println(Arrays.toString(arr));
               }
              // System.out.println(Arrays.toString(arr));
           }

	}
}
