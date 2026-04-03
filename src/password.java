import java.util.Scanner;

public class password {
    public static void main(String[] arg) {
    
        Scanner s=new Scanner(System.in);
        String password="aaa123";
    for(;;){
        System.out.println("請輸入密碼：");
        String n1=s.next();

        if (n1.equals(password)) {
            System.out.println("密碼輸入正確");
            break;            
        }

        else{
            System.out.println("密碼輸入錯誤，再試一次");
        }
    }
    }
    
}
