import java.util.Scanner;
class A 
{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int a,b;
        a=sc.nextInt();
        b=sc.nextInt();

        int Sum=a+b;
        System.out.println(Sum);
        sc.close();
    }
}