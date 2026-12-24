/* Triplet with target sum (brute force)
Given an array and target T, find three values at three different indices whose sum is T. Check every valid triple and report a
matching triplet or that none exists.*/
import java.util.*;
public class tripletwithtargetsum{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        boolean targetfound=false;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    if(arr[i]+arr[j]+arr[k]==target){
                        targetfound=true;
                        System.out.println(i+","+j+","+k);
                    }
                }
            }
        }
        if(targetfound==false){
            System.out.println("No valid pair exists");
        }

       }
}