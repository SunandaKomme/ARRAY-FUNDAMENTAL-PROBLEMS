/*Union of sorted arrays Return the sorted collection of values appearing in either sorted array. Include each distinct value only once.*/
import java.util.*;
public class unionofsortedarrays{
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
       
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        ArrayList<Integer> list=new ArrayList<>();
        int i=0;
        int j=0;
        while(i<arr1.length&&j<arr2.length){
            if(arr1[i]<arr2[j]){
                list.add(arr1[i]);
                int value1=arr1[i];
                while(i<arr1.length&&arr1[i]==value1){
                i++;
                }
            }else if(arr2[j]<arr1[i]){
                list.add(arr2[j]);
                int value2=arr2[j];
                while(j<arr2.length&&arr2[i]==value2){
                    j++;
                }
            }else{
                list.add(arr1[i]);
                int value=arr1[i];
                while(i<arr1.length&&arr1[i]==value){
                    i++;
                }
                while(j<arr2.length&&arr2[j]==value){
                          j++;
                }
               
            }



        }
        while(i<arr1.length){
            list.add(arr1[i]);
            int value=arr1[i];
            while(i<arr1.length&&arr1[i]==value){
                    i++;
                }
        }
        while(j<arr2.length){

            list.add(arr2[j]);
            int value=arr2[j];

            while(j<arr2.length&&arr2[j]==value){
                j++;
            }
        }
        System.out.println(list);

    }}
