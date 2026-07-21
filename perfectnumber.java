import java.util.Scanner;

 public class perfectnumber{
        public static boolean isperfectNumber(int number){
            int sum=0;
            for(int i=1;i<number;i++){
                if(number % i==0){
                    sum=sum+i;
                }
            }
            if(sum == number){
                return true;
            }else{
                return false;
            }


        }
        public static void main(String args[]){
            Scanner sc = new Scanner(System.in);
            int number = sc.nextInt();
            boolean result = isperfectNumber(number);
            if(result){
                System.out.println("the given number is perfect number");
            }else{
                System.out.println("not a perfect number");
            }
        }
 }