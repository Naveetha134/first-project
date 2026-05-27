public class polymor {
    int add1(int a, int b,int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}
class main {
    public static void main(String[] args) {
        polymor obj = new polymor();
        System.out.println(obj.add1(9,8,7));
        System.out.println(obj.add(8, 9));
    }
}
