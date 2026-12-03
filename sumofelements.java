//sum of all elements in array
import java.util.*;
public class sumofelements{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<n;i++){
           sum=sum+arr[i];
        }
        System.out.println("Sum of all elements of the array is "+sum);
    }
}