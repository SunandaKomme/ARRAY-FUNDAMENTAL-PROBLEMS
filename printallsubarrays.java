/*Print all subarrays
Print every contiguous, non-empty portion of the array. For [1,2,3], these are [1], [1,2], [1,2,3], [2], [2,3] and [3].*/
import java.util.*;
public class printallsubarrays{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
          for(int j=i;j<n;j++){
            for(int k=i;k<=j;k++){
                System.out.println(arr[k]+" ");
            }
            System.out.println();
          }
    }
}
}