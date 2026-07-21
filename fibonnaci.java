import java.util.Scanner;

public class fibonnaci{
    public static void calculate(int number){
        int a=0;
        int b=1;
        System.out.print(a+" "+b+" ");
        for(int i =0 ;i<number-2;i++){
            int next = a+b;
            System.out.print(next+" ");
            a=b;
            b=next;
        }
      

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        calculate(number);
    }
}