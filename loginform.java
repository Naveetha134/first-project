import java.util.Scanner;

public class loginform {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String username = "hema";
        String password = "1234";

        System.out.print("Enter user name");

        String user = scanner.nextLine();
        System.out.print("Enter user passwod");
        String pass = scanner.nextLine();

        if (user.equals(username) && pass.equals(password))// condition check success or fails
        {
            System.out.println("success");
        } else {
            System.out.println("fail");

        }

        scanner.close();
    }
}
