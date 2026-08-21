package vn.edu.eaut.lab8.repository;

import vn.edu.eaut.lab8.model.Product;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ProductRepository {
    private static final List<Product> STORE = Collections.synchronizedList(new ArrayList<>());
    private static final AtomicInteger SEQ = new AtomicInteger(1);

    static {
        STORE.add(new Product(SEQ.getAndIncrement(), "Laptop Dell", 15000000, 5, "Laptop cao cấp"));
        STORE.add(new Product(SEQ.getAndIncrement(), "Mouse Logitech", 500000, 20, "Mouse không dây"));
    }

    public List<Product> findAll() {
        return new ArrayList<>(STORE);
    }

    public void save(Product product) {
        if (product.getId() == 0) {
            product.setId(SEQ.getAndIncrement());
            STORE.add(product);
        } else {
            for (int i = 0; i < STORE.size(); i++) {
                if (STORE.get(i).getId() == product.getId()) {
                    STORE.set(i, product);
                    return;
                }
            }
            STORE.add(product);
        }
    }

    public void delete(Product product) {
        STORE.removeIf(p -> p.getId() == product.getId());
    }
}
