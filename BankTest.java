import java.util.ArrayList;

public class BankTest {
    public static void main(String[] args) {
        BankAccount a = new BankAccount();

        ArrayList<Thread> threads = new ArrayList<>();
        int num_depositor = 3;
        int num_withdrawer = 3;
        int VALUE = 100;
        int ROUND = 10000;

        for(int i=0;i<num_depositor;i++){
            Thread x = new Thread(new Depositor(a, VALUE, ROUND));
            threads.add(x);
        }

        for(int i=0;i<num_withdrawer;i++){
            Thread y = new Thread(new Withdrawer(a, VALUE, ROUND));
            threads.add(y);
        }

    // สั่งทำงาน
    for (Thread thread : threads){
        thread.start();
    }
    // ทำงานจนเสร็จ
    try {
        for(Thread thread : threads){
            thread.join();
        }
    } catch (Exception e) {
        System.out.println(e);
    }
    System.out.println("Excepted value : "+((num_depositor+VALUE+ROUND)-(num_withdrawer+VALUE+ROUND)));
    System.out.println("Real value : "+a.getBalance());
    }
}
