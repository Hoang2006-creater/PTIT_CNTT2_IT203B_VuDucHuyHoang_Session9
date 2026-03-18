package ProductManager;

import Entity.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductDatabase {
    static List<Product> list = new ArrayList<>();

    public static void addLIst(Product product){
        list.add(product);
    }
    public static void updateProduct(String id){
        list.stream().findAny(id);
    }
}
