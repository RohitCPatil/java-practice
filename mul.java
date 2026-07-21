
import java.util.Scanner;
class mul{
    public static void main(String[] args){
        int t;
        Scanner sc =new Scanner(System.in);
        int n= sc.nextInt();
        for(int i= 1 ; i <= 10; i++){
            t = n*i;
              System.out.println(n + "*" + i +"=" + t);
        }
          
    }
}