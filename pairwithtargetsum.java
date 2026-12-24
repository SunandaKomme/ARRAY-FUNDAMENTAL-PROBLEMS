/*Pair with target sum (brute force)
Given an array and target T, find two values at different indices whose sum is T. First check every possible pair. Return their
indices or report that no pair exists.*/

import java.util.*;
public class pairwithtargetsum{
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
                if(arr[i]+arr[j]==target){
                    targetfound=true;
                    System.out.println(i+","+j);
                }
            }
        }
        if(targetfound==false){
            System.out.println("The target pair not found");
        }
    }
}