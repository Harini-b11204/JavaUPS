import java.util.*;
interface BankData{
  void deposit(int amt);
  void withdraw(int amt);
}
public class Main implements BankData{
    int balance=0;
    public void deposit(int amt){
      balance+=amt;
      System.out.println("Balance after deposit: "+balance);
    }
    public void withdraw(int amt){
      if(amt>balance){
        System.out.println("Insufficient balance for withdrawal");
      }else{
        balance-=amt;
      }
      System.out.println("Balance after withdraw:"+balance);
    }
    public static void main(String[] args) {
      //System.out.println("Hello, World!");
      Scanner sc=new Scanner(System.in);
      Main obj=new Main();
      String depo=sc.next();
      int depositamt=sc.nextInt();
      obj.deposit(depositamt);
      String with=sc.next();
      int withdrawamt=sc.nextInt();
      obj.withdraw(withdrawamt);
  }
}
