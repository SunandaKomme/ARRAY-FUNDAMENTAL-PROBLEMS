import java.util.*;
public class secondsmallestdistinctelement{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        
           int smallest=arr[0];
           int count=0;
           for(int i=0;i<n;i++){
            if(arr[i]==smallest){
                count++;
            }

           }
           if(count==0){
            System.out.println("Second smallest distinct element is "+arr[1]);
           }else{
            System.out.println("Second smallest distinct element is "+arr[n-1-count]);
           }
        
    }}
