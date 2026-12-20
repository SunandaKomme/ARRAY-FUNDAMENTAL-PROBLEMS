/*Missing number from 1 to n An array contains distinct values chosen from 1 through n, 
with exactly one value missing. Find and return the missing value.*/
import java.util.*;
public class missingnumberfrom1ton{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
          arr[i]=sc.nextInt();
        }
        for(int i=0;i<n-1;i++){
            if(arr[i+1]==arr[i]+1){
                continue;
            }else {
                System.out.println(arr[i]+1);
                
            }
        }
    }
}