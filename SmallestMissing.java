import java.util.*;
public class SmallestMissing {
    public static void main(String[] args) {
        int[] arr={3,4,-1,1};
        Arrays.sort(arr);
        int missing=1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==missing){
                missing++;
            }

        }
        System.out.println(missing+"");

    }
    
}
