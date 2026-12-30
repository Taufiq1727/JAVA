public class FuncOverloading {
    public static int sum(int a, int b){
        return a+b;
    }
    public static int sum(int a , int b , int c){
        return a+b+c;
    }

    //funcoverloading using data types

    public static int add(int a, int b){
        return a+b;
    }
    public static float add(float a, float b){
        return a+b;
    }

    public static void main(String[] args) {
        System.out.println(sum(3,5));
        System.out.println(sum(5,3,4));
        System.out.println(add(2, 7));
        System.out.println(add(3.2f, 2.4f));
    
    }
}
