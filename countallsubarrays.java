/*Count all subarrays
Count the number of contiguous, non-empty subarrays in an array of length n.*/
import java.util.*;
public class countallsubarrays{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");
                }
                System.out.println();
                count++;
            }
        }
        System.out.println("Count of subarrays: "+count);
    }
}