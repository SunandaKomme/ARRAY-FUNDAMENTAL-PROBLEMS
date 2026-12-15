 /*Right rotate by one
  Move the last element to the first position and shift every other element one place right. Example: [1,2,3,4] becomes [4,1,2,3].*/

  import java.util.*;
  public class rightrotatebyone{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int temp=arr[n-1];
        for(int i=n-1;i>0;i--){
            arr[i]=arr[i-1];
        }
        arr[0]=temp;
        System.out.print(Arrays.toString(arr));
           
        }
    }
  