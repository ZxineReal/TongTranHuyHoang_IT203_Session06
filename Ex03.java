public class Ex03 {
    public static class Product {
        private String productId;
        private String productName;
        private double price;

        public Product() {
        }

        public Product(String productId, String productName, double price) {
            this.productId = productId;
            this.productName = productName;
            this.price = price;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            if (price > 0) {
            this.price = price;
            }
        }

        public void printInfo() {
            System.out.println("Mã sản phẩm: " + this.productId);
            System.out.println("Tên sản phẩm: " + this.productName);
            System.out.println("Giá: " + this.price);
        }
    }

    public static void main(String[] args) {
        Product p = new Product();
        p.setProductId("PD01");
        p.setProductName("Bút chì");
        p.setPrice(-1);
        p.printInfo();
    }
}
