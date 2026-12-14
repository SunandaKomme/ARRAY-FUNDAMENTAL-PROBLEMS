//Compare arrays 
//Determine whether two arrays have equal lengths and exactly the same value at every corresponding index.
import java.util.*;
public class comparearrays{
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
        boolean twoarraysarenotsame=false;
        if(arr1.length!=arr2.length){
            twoarraysarenotsame=true;
        }
        else if(arr1.length==arr2.length){
        for(int i=0;i<n1;i++){
            if(arr1[i]!=arr2[i]){
            twoarraysarenotsame=true;
            break;
            }
        }
        }
        if(twoarraysarenotsame==true){
            System.out.println("Both arrays are not equal");
        }
        else{
            System.out.println("Both arrays are same");
            }
        }
    }

