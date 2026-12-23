/* Product except self (brute force)
For each index i, multiply every array element except arr[i]. Return a result array. Do not use division; consider arrays containing
zero.*/

import java.util.*;
public class productexceptitself{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            int product=1;
            for(int j=0;j<n;j++){
                if(i!=j){
                    product=product*arr[j];

                }
            }
            list.add(product);
        }
        System.out.println(list);
    }
}