/*Maximum consecutive ones
Given a binary array, return the length of the longest uninterrupted run of 1s*/

import java.util.*;
public class maximumconsecutiveones{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int maxcount=0;
        for(int i=0;i<n;i++){
            int count=0;
            if(arr[i]==1){
                count++;
            for(int k=i-1;k>=0;k--){
                if(arr[k]==1){
                    count++;
                }else{
                    break;
                }
            }
            
            for(int j=i+1;j<n;j++){
                if(arr[j]==1){
                    count++;
                }else{
                    break;
                }
            }
    
            }
            if(count>maxcount){
                maxcount=count;
            }
        }
        System.out.println("Maximum length of consecutive ones: "+maxcount);

    }}
