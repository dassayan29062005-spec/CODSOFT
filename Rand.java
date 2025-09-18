import java.util.*;
 
 class Rndgen {

     int r ;
     Rndgen(){
        r= (int)(Math.random()*10)+1;
     }
    int get(){
        return r;
    }
}

class Check {
    int n;
    Rndgen rd;
    Check(int n, Rndgen r){
        this.n=n;
        this.rd=r;
    }
    void res(){
        if (n==rd.get()){
        System.out.print("CONGRATULATION!!!");
    }
    else if(n>rd.get()){
        System.out.println("Too high! Try again.");
    }
    else{
        
         System.out.println("Too low! Try again.");
    }
    }

    
}

public class Rand {
    public static void main(String[] args) {
        
         Scanner s=new Scanner(System.in);
         String ch;
        System.out.println("I'm thinking of a number between 1 and 10.");
        System.out.println("You have 5 attempts to guess it!");
       int c=0,level=1;
       System.out.println("LEVEL :1");
        while (true) {
             Rndgen rn=new Rndgen();
            while (true) {
                 System.out.println("Enter Your Guess: ");
                int n= s.nextInt();
                c++;
                Check ck= new Check(n,rn);
               //System.out.println(ck.rd.get());
                 ck.res();
                if(n==rn.get()){
                   
                    break;

                }
                
                
            }
            System.out.println(" You guessed the number in "+c+" attempts.");
            System.out.println("LEVEL "+level+" COMPLETED!!");
            c=0;
            System.out.println("Do you want to play another level? (yes/no):");
            s.nextLine();
            ch=s.nextLine();
            if(!ch.equalsIgnoreCase("yes")){
                System.out.println("--------------------------------------------------------------");
                break;
            }
            System.out.println("--------------------------------------------------------------");
            level++;
            System.out.println("LEVEL :"+level);
            
        }
       
        
        
    }
}
