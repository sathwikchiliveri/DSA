package SortingAlgo;

import java.util.Arrays;

public class insertionsort {
    public static void main(String[] args) {
           int arr[]={12,56,23,7,2};
           int n=arr.length;
           
           for(int i=0;i<=n-1;i++){
               int j=i;           
           while(j>0&&arr[j-1]>arr[j]){
              
                   int temp=arr[j-1];
                   arr[j-1]=arr[j];
                   arr[j]=temp;
               j--;
                    System.out.println(Arrays.toString(arr));
               }
              // System.out.println(Arrays.toString(arr));
           }

	}


}
