/*Remove repeated values in place so each distinct value appears once.Return the number of unique values .
Place the result in the beginning of the original array*/

import java.util.*;
public class removeduplicatesfromsortedarray{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        int uniquevalues=0;
        
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            boolean isDuplicate=false;
            for(int k=0;k<i;k++){
                if(arr[i]==arr[k]){
                    isDuplicate=true;
                    break;
                   }
            }
            if(isDuplicate==false){
                arr[uniquevalues]=arr[i];
                uniquevalues++;
            }
            
        }
        System.out.println("Number of unique values: "+uniquevalues);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

    }}
