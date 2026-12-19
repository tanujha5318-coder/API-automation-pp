package Dec16;

public class FibonacciSeries {
    public static void main(String[] args) {
        int n = 10;
        int firstNum=0;
        int secNum=1;
        int nextNum;

        for (int i =1;i<=n;i++){
            System.out.print(firstNum +" , ");
            nextNum = firstNum+secNum;
            firstNum=secNum;
            secNum=nextNum;
        }
    }
}
