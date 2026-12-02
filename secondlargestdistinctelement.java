import java.util.*;
public class secondlargestdistinctelement{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                   int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        int count=0;
        int largest=arr[n-1];
         for(int i=0;i<n;i++){
            if(arr[i]==largest){
                count++;
            }
         }
         
         if(count>0){
            System.out.print("Second largest distinct element is "+arr[n-1-count]);
         }else{
            System.out.print("Second largest distinct element is "+arr[n-2]);
         }
        

    }}

