/*Longest run of equal values
Find the length of the longest contiguous section in which every element has the same value*/
import java.util.*;
public class longestrunofequalvalues{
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
            for(int k=i-1;k>=0;k--){
                if(arr[i]==arr[k]){
                    count++;
                }else{
                    break;
                }

            }
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    count++;
                }else{
                    break;
                }
            }
            if(count>maxCount){
                maxCount=count;
            }
        }
        System.out.println("Longest run of equal values: "+maxCount);

    }}
