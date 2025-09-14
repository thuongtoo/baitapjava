import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Store store = new Store();
        Scanner sc = new Scanner(System.in);

        // du lieu mau
        store.addProduct(new Product("Iphone 15", "Dien thoai", 20000, 10, "Hang Apple moi"));
        store.addProduct(new Product("Samsung S24", "Dien thoai", 18000, 8, "Hang Samsung"));
        store.addProduct(new Product("Dell XPS", "Laptop", 30000, 5, "Laptop cao cap"));

        int choice;
        do {
            System.out.println("\n MENU ");
            System.out.println("1. Cap nhat san pham");
            System.out.println("2. Hien thi san pham theo gia");
            System.out.println("3. Hien thi san pham theo danh muc");
            System.out.println("4. Tinh tong gia tri hang ton kho theo danh muc");
            System.out.println("5. Giam gia san pham");
            System.out.println("6. Dat hang");
            System.out.println("0. Thoat");
            System.out.print(" Chon: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Ten san pham: ");
                    String name1 = sc.nextLine();
                    System.out.print("Gia mi: ");
                    double price = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Mo ta moi: ");
                    String desc = sc.nextLine();
                    store.updateProduct(name1, price, desc);
                    break;
                case 2:
                    store.showProductsByPrice();
                    break;
                case 3:
                    System.out.print("Danh muc: ");
                    String cat = sc.nextLine();
                    store.showProductsByCategory(cat);
                    break;
                case 4:
                    System.out.print("Danh muc: ");
                    String cat2 = sc.nextLine();
                    store.totalValueByCategory(cat2);
                    break;
                case 5:
                    System.out.print("Ten san pham: ");
                    String name2 = sc.nextLine();
                    System.out.print("Phan tram giam gia: ");
                    double discount = sc.nextDouble();
                    store.applyDiscount(name2, discount);
                    break;
                case 6:
                    System.out.print("Ten san pham: ");
                    String name3 = sc.nextLine();
                    System.out.print("So luong: ");
                    int qty = sc.nextInt();
                    store.orderProduct(name3, qty);
                    break;
                case 0:
                    System.out.println(" Thoat chuong trinh...");
                    break;
                default:
                    System.out.println(" Lua chon khong hop le!");
            }
        } while (choice != 0);

        sc.close();
    }
}
