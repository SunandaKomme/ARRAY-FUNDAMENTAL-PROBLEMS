/*Pivot index
Return an index where the sum before it equals the sum after it. Exclude the pivot element from both sums*/
import java.util.*;
public class pivotindex{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
        int sum1=0;
        int sum2=0;
            for(int k=0;k<i;k++){
                sum1=sum1+arr[k];
            }
            for(int j=i+1;j<n;j++){
                sum2=sum2+arr[j];
            }
            if(sum1==sum2){
                System.out.print(i+" ");
            }
        }
        
    }}
