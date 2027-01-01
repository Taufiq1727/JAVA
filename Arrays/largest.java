import java.util.*;
public class largest {
    public static int getLargest(int numbers[]){
        int largest = Integer.MIN_VALUE;

        for(int i =0 ; i<numbers.length ; i++){
            if(largest < numbers[i]){
                largest = numbers[i];
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        int n[] = {1,2,3,4,5};
        System.out.println(getLargest(n));
    }
}
