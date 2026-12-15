/* Intersection of sorted arrays Return the values that appear in both sorted arrays.
 Clarify whether repeated shared values should appear once or according to their frequency*/
 import java.util.*;
 public class intersectionofsortedarrays{
    public static void main(String[]args){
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
        int i=0;
        int j=0;
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        ArrayList<Integer> list=new ArrayList<>();
        while(i<n1&&j<n2){
            if(arr1[i]<arr2[j]){
                i++;
            }else if(arr2[j]<arr1[i]) {
                j++;
            }else{
                list.add(arr1[i]);
                int value=arr1[i];
                while(i<arr1.length&&arr1[i]==value){
                    i++;
                }while(j<arr2.length&&arr2[j]==value){
                    j++;
                }

            }

      } 
      System.out.print(list);
   }

 }