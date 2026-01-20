package server;

import java.util.List;

public class ProductService implements ProductServiceInterface {
    ProductRepository productRepository = new ProductRepository();

    @Override
    public void 상품등록(String name, int price, int qty) {
        int result = productRepository.insert(name,price,qty);
        if (result == -1) throw new RuntimeException("SQL Error");
    }

    @Override
    public List<Product> 상품목록() {
        return productRepository.findAll();
    }

    @Override
    public Product 상품상세(int id) {
        Product p = productRepository.findById(id);
        if (p == null) throw new RuntimeException("id not found");
        return p;
    }

    @Override
    public void 상품삭제(int id) {
        int result = productRepository.deleteById(id);
        if (result == 0) throw new RuntimeException("id not found");
        if (result == -1) throw new RuntimeException("SQL Error");

    }
}
