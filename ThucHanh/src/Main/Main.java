package Main;

import Entity.Product;
import Factory.ProductFactory;
import ProductManager.ProductDatabase;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();

        while (true) {
            System.out.println("\n------ QUẢN LÝ SẢN PHẨM ------");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xem danh sách");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xoá");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("1. Physical | 2. Digital");
                    int type = Integer.parseInt(sc.nextLine());
                    Product p = ProductFactory.createProduct(type, sc);
                    db.addProduct(p);
                    System.out.println("Thêm thành công!");
                    break;

                case 2:
                    for (Product prod : db.getAllProducts()) {
                        prod.displayInfo();
                    }
                    break;

                case 3:
                    System.out.print("Nhập ID cần sửa: ");
                    String idUpdate = sc.nextLine();
                    Product prodUpdate = db.findById(idUpdate);

                    if (prodUpdate != null) {
                        System.out.print("Tên mới: ");
                        prodUpdate.setName(sc.nextLine());

                        System.out.print("Giá mới: ");
                        prodUpdate.setPrice(Double.parseDouble(sc.nextLine()));

                        System.out.println(" Cập nhật thành công!");
                    } else {
                        System.out.println(" Không tìm thấy!");
                    }
                    break;



                case 5:
                    System.out.println("Thoát...");
                    return;

                default:
                    System.out.println(" Lựa chọn không hợp lệ!");
            }
        }
    }
}