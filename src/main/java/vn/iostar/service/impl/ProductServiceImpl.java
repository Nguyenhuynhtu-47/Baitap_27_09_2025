package vn.iostar.service.impl;

import vn.iostar.entity.Product;
import vn.iostar.repository.ProductRepository;
import vn.iostar.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepo;

    public ProductServiceImpl(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepo.findByCategoryId(categoryId);
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepo.findById(id);
    }

    @Override
    public Product createProduct(Product product) {
        return productRepo.save(product);
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        Optional<Product> opt = productRepo.findById(id);
        if(opt.isPresent()){
            Product p = opt.get();
            if(product.getTitle() != null) p.setTitle(product.getTitle());
            if(product.getDescription() != null) p.setDescription(product.getDescription());
            if(product.getQuantity() != 0) p.setQuantity(product.getQuantity());
            if(product.getPrice() != 0) p.setPrice(product.getPrice());
            return productRepo.save(p);
        }
        return null;
    }

    @Override
    public boolean deleteProduct(Long id) {
        if(productRepo.existsById(id)){
            productRepo.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public List<Product> getProductsSortedByPrice() {
        return productRepo.findAllByOrderByPriceAsc();
    }
}
