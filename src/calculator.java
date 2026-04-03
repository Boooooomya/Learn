import java.util.Scanner;

public class calculator {
    public static void main(String[] arg) {
        Scanner s = new Scanner(System.in);
        System.err.println("請輸入第一個數字");
        double n1=s.nextDouble();
        System.out.println("請輸入要做的運算");
        String op=s.next();
        System.err.println("請輸入第二個數字");
        double n2=s.nextDouble();
        
        switch (op) {
            case "+":
                System.out.println(n1+n2);
                break;
            case "-":
                System.out.println(n1-n2);
                break;
            case "*":
                System.out.println(n1*n2);
                break;
            case "/":
                System.out.println(n1/n2);
                break;
            default:
                System.out.println("不支援計算");
                break;
        } 

        }
};
