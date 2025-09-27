package vn.iostar.service.impl;

import vn.iostar.entity.Category;
import vn.iostar.repository.CategoryRepository;
import vn.iostar.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepo;

    public CategoryServiceImpl(CategoryRepository categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }

    @Override
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepo.findById(id);
    }

    @Override
    public Category createCategory(Category category) {
        return categoryRepo.save(category);
    }

    @Override
    public Category updateCategory(Long id, Category category) {
        Optional<Category> opt = categoryRepo.findById(id);
        if(opt.isPresent()){
            Category c = opt.get();
            if(category.getName() != null) c.setName(category.getName());
            if(category.getImages() != null) c.setImages(category.getImages());
            return categoryRepo.save(c);
        }
        return null;
    }

    @Override
    public boolean deleteCategory(Long id) {
        if(categoryRepo.existsById(id)){
            categoryRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
