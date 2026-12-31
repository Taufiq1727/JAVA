public class HollowRecatngle {
    public static void hollowRectangle(int rows,int cols){
        for(int i = 1; i<=rows; i++){
            for(int j = 1; j<=cols; j++){
                //cell - (i,j)
                if(i == 1 || i == rows || j == 1 || j == cols){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.err.println();
        }
    }

    public static void main(String[] args) {
        hollowRectangle(5, 4);
    }
}
