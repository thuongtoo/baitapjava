import java.util.*;

public class Store {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public void updateProduct(String name, double newPrice, String newDesc) {
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                p.setPrice(newPrice);
                p.setDescription(newDesc);
                System.out.println("Da cap nhat san pham: " + p);
                return;
            }
        }
        System.out.println("Khong tim thay san pham!");
    }

    public void showProductsByPrice() {
        products.sort(Comparator.comparingDouble(Product::getPrice));
        System.out.println("Danh sach san pham theo gia ");
        products.forEach(System.out::println);
    }

    public void showProductsByCategory(String category) {
        System.out.println(" Danh sach san pham cho danh muc: " + category + " ");
        for (Product p : products) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                System.out.println(p);
            }
        }
    }

    public void totalValueByCategory(String category) {
        double sum = 0;
        for (Product p : products) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                sum += p.totalValue();
            }
        }
        System.out.println(" Tong gia tri ton kho cho danh muc '" + category + "' = " + sum);
    }

    public void applyDiscount(String name, double percent) {
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                p.applyDiscount(percent);
                System.out.println("Da giam gia " + percent + "% cho " + p);
                return;
            }
        }
        System.out.println("Khong tim thay san pham!");
    }

    public void orderProduct(String name, int quantity) {
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                if (quantity <= p.getQuantity()) {
                    double total = p.getPrice() * quantity;
                    System.out.println("Dat hang thanh cong . Tong tien = " + total);
                } else {
                    System.out.println(" Khong du so luong ton kho!");
                }
                return;
            }
        }
        System.out.println(" Khong tim thay san pham!");
    }
}
