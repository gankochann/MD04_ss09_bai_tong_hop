package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.com.model.Category;
import ra.com.repository.ipm.CategoryIpl;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryIpl categoryIpl;

    public List<Category> findAll(){
        return categoryIpl.findAll();
    }
}
