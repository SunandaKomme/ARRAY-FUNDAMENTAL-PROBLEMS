/*Replace with greatest element to right
Replace each element with the greatest value strictly to its right. Replace the final element with -1 because nothing is to its right.*/
import java.util.*;
public class replacewithgreatestelementtoright{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(i==n-1){
                arr[i]=-1;
                list.add(arr[i]);
                break;
            }
            int max=arr[i+1];
            for(int j=i+1;j<n;j++){
                if(arr[j]>max){
                    max=arr[j];
                    
                }
            }
            list.add(max);
        }
        System.out.println(list);

        
    }}
