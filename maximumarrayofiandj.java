/* Maximum arr[j]-arr[i], j>i
Choose indices i and j where j is greater than i and maximise arr[j] - arr[i]. Return the maximum difference or report if no valid pair
exists.*/
import java.util.*;
public class maximumarrayofiandj{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int maximise=0;
        int difference;
        boolean maximum=false;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[j]>arr[i]){
                    maximum=true;
                 difference =arr[j]-arr[i];
                 if(difference>maximise){
                    maximise=difference;
                 }

                }
                
            }
        }
        if(maximum==false){
            System.out.println("No valid pair found");
        }
        else{
        System.out.println("Maximum difference: "+maximise);
        }
    }
}