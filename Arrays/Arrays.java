import java.util.*;

public class Arrays{
    public static void main(String[] args) {
        int marks[] = new int[50];
        int numbers [] = {1,2,3};
        String fruits[] = {"apple", "mango" , "orange"};

        Scanner sc = new Scanner(System.in);

        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();
        System.out.println(marks[0]);

    }
}