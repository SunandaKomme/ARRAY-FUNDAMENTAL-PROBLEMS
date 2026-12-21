/*Given an integer array, find and return the element that appears the maximum number of times in the array.

If multiple elements have the same maximum frequency, return the smallest element among them.*/

import java.util.*;
public class maximumfrequencyelement{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int max=arr[0];
        int maxCount=0;
        for(int i=0;i<n;i++){
            int count=1;
            boolean alreadyCounted=false;
            for(int k=0;k<i;k++){
                if(arr[i]==arr[k]){
                    alreadyCounted=true;
                    break;
                }
            }
            if(alreadyCounted){
                continue;
            }
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }if(count>maxCount||(count==maxCount&&arr[i]<max)){
                maxCount=count;
                max=arr[i];
            }

         
        }
        System.out.println("Maximum frequency in the element "+max);

    }
}