import java.util.Scanner;

public class Ex02 {
    public static class Account {
        Scanner sc = new Scanner(System.in);
        public String username;
        private String password;
        public String email;

        public Account(String username, String password, String email) {
            this.username = username;
            this.password = password;
            this.email = email;
        }

        public void changePassword() {
            System.out.println("Mời bạn nhập mật khẩu hiện tại:");
            String currentPassword = sc.nextLine();
            if (currentPassword.equals(this.password)) {
                System.out.println("Mời bạn nhập mật khẩu mới");
                String newPassword = sc.nextLine();
                this.password = newPassword;
                System.out.println("Đổi mật khẩu thành công");
            } else {
                System.out.println("Mật khẩu không trùng khớp");
            }
        }

        public void printInfo() {
            System.out.println("Username: " + this.username);
            System.out.println("Email: " + this.email);
        }
    }

    public static void main(String[] args) {
        Account ac01 = new Account("nva", "nva12345", "nva@gmail.com");
        ac01.changePassword();
        ac01.printInfo();
    }
}
