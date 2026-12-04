package SortingAlgo;
import java.util.*;
public class Selectionsort { 
public static void  selectionsort(int []arr,int n){   
   for(int i=0;i<=n-2;i++){
      int mini=i;
      for(int j=i;j<=n-1;j++){
    if(arr[j]<arr[mini]){
        mini=j;
    } 
      }
      int temp=arr[mini];
      arr[mini]=arr[i];
      arr[i]=temp;
 }
return;
}
public static void main(String []args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter the size of array:");
int n=sc.nextInt();
int []arr= new int [n];
for(int i=0;i<=n-1;i++){
    arr[i]=sc.nextInt();
}
System.out.println(Arrays.toString(arr));
selectionsort(arr, n);
System.out.println(Arrays.toString(arr));
sc.close();
}
}