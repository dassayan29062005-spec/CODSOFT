import java.util.*;


class account {
    private double money;
    double get(){
        return money;
    }
    void set(double m){
        money=m;
    }
}
public class atm {
    account a=new account();
    
    void withdraw(double m){
        
        if(m>0&&m<=a.get()){
            a.set(a.get()-m);
            System.out.println("SUCCESSFULLY WITHDRAW!!!");
        }
        else{
            System.out.println("FAILED!!!");
        }
    }
    void deposit(double m){
        
        if (m>0) {
            a.set(a.get()+m);
            System.out.println("SUCCESSFULLY DEPOSIT!!!");
        }
        else{
            System.out.println("FAILED!!!");
        }
    }
    double balance(){
        double b=a.get();
        return b;
    }
    
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("WELCOME TO ATM");
        atm a=new atm();
         double m;
        
        while (true) {
            System.out.println("--------------------------------------------------------------------");
            System.out.println("1.WITHDRAW\n2.DEPOSIT\n3.CHECK BALANCE\n4.EXIT\n");
            System.out.println("--------------------------------------------------------------------");
            System.out.println(" Enter your choice:");
        int n=s.nextInt();
        switch (n) {
            case 1:
                System.out.println("Enter amount :");
                m=s.nextDouble();
                a.withdraw(m);
                break;
            case 2:System.out.println("Enter amount :");
                 m=s.nextDouble();
                 a.deposit(m);
                break;
            case 3:
            System.out.println("TOTAL BALANCE: "+a.balance());
              
            
            break;

            case 4:
            System.out.println("----------------------STOP OPERATION-----------------------");
            System.exit(0);
            default:
                break;
        }
    }
        }
        
}
