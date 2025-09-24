package SpringBootJSP.Services.Impl;

import SpringBootJSP.entity.Category;
import SpringBootJSP.entity.Users;
import SpringBootJSP.Repository.CategoryRepository;
import SpringBootJSP.Services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Page<Category> findAll(int page, int size) {
        return categoryRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public Optional<Category> findById(int id) {
        return categoryRepository.findById(id);
    }

    @Override
    public Page<Category> searchByName(String keyword, int page, int size) {
        return categoryRepository.findByNameContainingIgnoreCase(keyword, PageRequest.of(page, size));
    }

    @Override
    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public void deleteById(int id) {
        categoryRepository.deleteById(id);
    }

	@Override
	public List<Category> findByUser(Users user) {
		// TODO Auto-generated method stub
		return categoryRepository.findByUser(user);
	}

	@Override
	public Page<Category> findByUser(Users user, int page, int size) {
		// TODO Auto-generated method stub
		return categoryRepository.findByUser(user, PageRequest.of(page, size));
	}
}
