public class encapsulation {
    private int balance = 2000;

    public void deposit(int amount) {
        balance += amount;
    }

    public int getbalance() {
        return balance;
    }
}

class atm {
    public static void main(String[] args) {

        encapsulation s = new encapsulation();
        s.deposit(500);
        System.out.println(s.getbalance());

    }
}