 /*Merge two sorted arrays Combine two already sorted arrays into one sorted array. 
 Include repeated values unless the prompt says to remove duplicates.*/
 import java.util.*;
 public class mergetwosortedarrays{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int[]arr1=new int[n1];
        int[]arr2=new int[n2];
        for(int i=0;i<n1;i++){
            arr1[i]=sc.nextInt();
        }
        for(int i=0;i<n2;i++){
            arr2[i]=sc.nextInt();
        }
    ArrayList<Integer> arr=new ArrayList<>();
        int k=0;
        int m=0;
        while(k<n1&&m<n2){
            if(arr1[k]==arr2[m]){
                arr.add(arr1[k]);
                arr.add(arr2[m]);
                k++;
                m++;
            }
            else if(arr1[k]<arr2[m]){
                arr.add(arr1[k]);
                k++;
            }
            else {
                arr.add(arr2[m]);
                m++;
            }
            
        }
        while(k<n1){
            arr.add(arr1[k]);
            k++;
        }
        while(m<n2){
            arr.add(arr2[m]);
            m++;
        }
        System.out.println(arr);
    }
}