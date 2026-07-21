import java.util.Scanner;
class printName{
    public static void PrintName(String name){
        System.out.println("hello " + name);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        PrintName(name);
    }
}