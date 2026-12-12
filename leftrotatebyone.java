//Left rotate by one .move the first element to the final position and shift every other element one place left
import java.util.*;
public class leftrotatebyone{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int temp=arr[0];
        for(int i=0;i<n;i++){
            if(i==n-1){
                System.out.print(temp);
            }
            else{
                System.out.print(arr[i+1]+" ");
            }

        }

    }
}