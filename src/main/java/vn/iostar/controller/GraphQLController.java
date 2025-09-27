package vn.iostar.controller;

import vn.iostar.entity.Category;
import vn.iostar.entity.Product;
import vn.iostar.entity.User;
import vn.iostar.repository.CategoryRepository;
import vn.iostar.repository.ProductRepository;
import vn.iostar.repository.UserRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
public class GraphQLController {

    private final ProductRepository productRepo;
    private final UserRepository userRepo;
    private final CategoryRepository categoryRepo;

    public GraphQLController(ProductRepository productRepo, UserRepository userRepo, CategoryRepository categoryRepo) {
        this.productRepo = productRepo;
        this.userRepo = userRepo;
        this.categoryRepo = categoryRepo;
    }

    // ========================= QUERIES =========================
    @QueryMapping
    public List<Product> allProductsSortedByPrice() {
        return productRepo.findAllByOrderByPriceAsc();
    }

    @QueryMapping
    public List<Product> productsByCategory(@Argument Long categoryId) {
        return productRepo.findByCategoryId(categoryId);
    }

    @QueryMapping
    public List<User> allUsers() {
        return userRepo.findAll();
    }

    @QueryMapping
    public List<Category> allCategories() {
        return categoryRepo.findAll();
    }

    @QueryMapping
    public Optional<User> userById(@Argument Long id) {
        return userRepo.findById(id);
    }

    @QueryMapping
    public Optional<Category> categoryById(@Argument Long id) {
        return categoryRepo.findById(id);
    }

    @QueryMapping
    public Optional<Product> productById(@Argument Long id) {
        return productRepo.findById(id);
    }

    // ========================= MUTATIONS =========================
    // ----- User -----
    @MutationMapping
    public User createUser(@Argument String fullname, @Argument String email,
                           @Argument String password, @Argument String phone) {
        User user = new User();
        user.setFullname(fullname);
        user.setEmail(email);
        user.setPassword(password);
        user.setPhone(phone);
        return userRepo.save(user);
    }

    @MutationMapping
    public User updateUser(@Argument Long id, @Argument String fullname,
                           @Argument String email, @Argument String password, @Argument String phone) {
        Optional<User> opt = userRepo.findById(id);
        if (opt.isPresent()) {
            User user = opt.get();
            if (fullname != null) user.setFullname(fullname);
            if (email != null) user.setEmail(email);
            if (password != null) user.setPassword(password);
            if (phone != null) user.setPhone(phone);
            return userRepo.save(user);
        }
        return null;
    }

    @MutationMapping
    public Boolean deleteUser(@Argument Long id) {
        if (userRepo.existsById(id)) {
            userRepo.deleteById(id);
            return true;
        }
        return false;
    }

    // ----- Category -----
    @MutationMapping
    public Category createCategory(@Argument String name, @Argument String images) {
        Category category = new Category();
        category.setName(name);
        category.setImages(images);
        return categoryRepo.save(category);
    }

    @MutationMapping
    public Category updateCategory(@Argument Long id, @Argument String name, @Argument String images) {
        Optional<Category> opt = categoryRepo.findById(id);
        if (opt.isPresent()) {
            Category category = opt.get();
            if (name != null) category.setName(name);
            if (images != null) category.setImages(images);
            return categoryRepo.save(category);
        }
        return null;
    }

    @MutationMapping
    public Boolean deleteCategory(@Argument Long id) {
        if (categoryRepo.existsById(id)) {
            categoryRepo.deleteById(id);
            return true;
        }
        return false;
    }

    // ----- Product -----
    @MutationMapping
    public Product createProduct(@Argument String title, @Argument int quantity,
                                 @Argument String desc, @Argument double price,
                                 @Argument Long userId, @Argument Long categoryId) {
        Optional<User> userOpt = userRepo.findById(userId);
        Optional<Category> catOpt = categoryRepo.findById(categoryId);
        if (userOpt.isPresent() && catOpt.isPresent()) {
            Product product = new Product();
            product.setTitle(title);
            product.setQuantity(quantity);
            product.setDescription(desc);
            product.setPrice(price);
            product.setUser(userOpt.get());
            product.setCategory(catOpt.get());
            return productRepo.save(product);
        }
        return null;
    }

    @MutationMapping
    public Product updateProduct(@Argument Long id, @Argument String title, @Argument Integer quantity,
                                 @Argument String desc, @Argument Double price) {
        Optional<Product> opt = productRepo.findById(id);
        if (opt.isPresent()) {
            Product product = opt.get();
            if (title != null) product.setTitle(title);
            if (quantity != null) product.setQuantity(quantity);
            if (desc != null) product.setDescription(desc);
            if (price != null) product.setPrice(price);
            return productRepo.save(product);
        }
        return null;
    }

    @MutationMapping
    public Boolean deleteProduct(@Argument Long id) {
        if (productRepo.existsById(id)) {
            productRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
