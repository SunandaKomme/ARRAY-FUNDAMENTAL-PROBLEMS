/* Leaders in array
An element is a leader if no element to its right is greater than it. Return all leaders in their original left-to-right order*/
import java.util.*;
public class leadersinarray{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            boolean greater=true;
            for(int j=i+1;j<n;j++){
                if(arr[i]<arr[j]){
                    greater=false;
                    break;
                }
            }
            if(greater){
            System.out.println("Leaders are: "+arr[i]);
            }
        }
    }}
