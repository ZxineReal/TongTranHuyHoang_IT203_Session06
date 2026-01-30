public class Ex06 {
    public static class User {
        private String userId;
        private String username;
        private String password;
        private String email;

        public User(String userId, String username, String password, String email) {
            this.userId = userId;
            this.username = username;
            setPassword(password);
            setEmail(email);
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            if (password == null || password.trim().isEmpty()) {
                System.out.println("Password không được để trống");
                return;
            }
            this.password = password;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            String p = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
            if (email == null) {
                System.out.println("Email không được để trống");
                System.out.println();
                return;
            }
            if (!email.matches(p)) {
                System.out.println("Email không đúng định dạng");
                System.out.println();
                return;
            }
            this.email = email;
        }

        public void printInfo() {
            System.out.println("Mã người dùng: " + this.userId);
            System.out.println("Username: " + this.username);
            System.out.println("Email: " + this.email);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        User u1 = new User("U1", "nva", "nva123" , "nva@gmail.com");
        u1.printInfo();
        User u2 = new User("U2", "ttd", "", "mynato1720@gmail.com");
        u2.printInfo();
        User u3 = new User("U3" , "pvd", "pvd12345", "pvd/gmail-com");
        u3.printInfo();
    }
}
