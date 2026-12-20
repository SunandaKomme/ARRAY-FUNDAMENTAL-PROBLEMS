 /*Check whether any value appears more than n/2 times
 Determine whether a value occurs strictly more than half the array length. Return true or false.*/

import java.util.*;
public class ifvalueappearsmorethannby2times{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int length=n/2;
        int valuegreaterthannby2=0;
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        boolean morelength=false;
        for(int i=0;i<n;i++){
        boolean alreadyCounted=false;
            int count=1;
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
           }
           if(count>length){
            valuegreaterthannby2++;
            }
        }
        if(valuegreaterthannby2>0){
            morelength=true;
            System.out.println(morelength);

        }else{
            System.out.println(morelength);
        }
    }
}