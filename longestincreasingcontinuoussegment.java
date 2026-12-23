/* Longest increasing contiguous segment
Find the maximum length of a contiguous section where each next value is strictly greater than the previous value*/
import java.util.*;
public class longestincreasingcontinuoussegment{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int maxCount=0;
        for(int i=0;i<n;i++){
            int count=1;
            for(int j=i+1;j<n;j++){
                if(arr[j]>arr[j-1]){
                    count++;
                        
                    }else{
                    break;
                }


            }
            if(count>maxCount){
                maxCount=count;
            }


    }
    System.out.println("Longest increasing continuous segment: "+maxCount);
    }
}