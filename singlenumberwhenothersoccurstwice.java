/*Single number when others occur twice- Every value appears exactly twice except 
one value that appears once. Find the value that appears once.*/
import java.util.*;
public class singlenumberwhenothersoccurstwice{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            int count=0;
            for(int k=0;k<i;k++){
                if(arr[i]==arr[k]){
                    count++;
                }
            }
            if(count>0){
             continue;
            }
            else{
               int value=arr[i];
               for(int j=i+1;j<arr.length;j++){
                    if(arr[j]==value){
                        count++;
                    }
                }
                if(count==0){
                    System.out.print(arr[i]+" ");
                }
            }
        }

            

    }}

