import java.util.*;
public class average {
public static int AverageCalculate(int  a, int  b, int  c){
    return (a+b+c)/3;
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("enter first number");
        int b = sc.nextInt();
        System.out.println("enter second number");
        int c = sc.nextInt();
        System.out.println("enter third number");
        int average = AverageCalculate(a,b,c);
        System.out.println("average is:" +average);
    
    }
}
