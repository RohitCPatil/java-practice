import java.util.Scanner;

public class armstrong{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int duplicate = number;
        int cube = 0;
        
        while(duplicate > 0){
            int  digit = duplicate % 10;
            cube= cube +(digit*digit*digit);
            duplicate = duplicate /10;
        }
    

        if(cube == number){
            System.out.println("given number is armstrong ");

        }else{
            System.out.println("not armstrong");
        }
    }
}