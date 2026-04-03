import java.util.Scanner;

public class test {
    
    
    // 賴冠豪寫的.
    public static void main(String[] args) {
    
    
    /* 
    Scanner s= new Scanner(System.in);
    System.out.println("請輸入文字");
    String op=s.next();
    */
    
    
        Scanner s=new Scanner(System.in);
        System.out.println("請輸入第一個數字");
        double n1=s.nextDouble();

        System.out.println("請輸入第二個數字");
        double n2=s.nextDouble();

        double n3 = 0;
    
        for(double x=n1; x<=n2; x++) {
            n3 += x;
        }
        System.out.println("數字總額是："+ n3);
    }
     
    

    //for迴圈運用

   
    /* 
    for迴圈的三個條件 
    第一個變數
    第二個條件
    一次要加多少
    ------------------------------------------------
    
    //while迴圈使用
    double n3 = 0;
    while(n1<=n2){
        result += n1;
        n1++;
    }
    System.out.println("數字總額是："+ n3);
    */
    
}
