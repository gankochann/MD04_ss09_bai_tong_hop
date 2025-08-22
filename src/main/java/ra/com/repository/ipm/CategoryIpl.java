package ra.com.repository.ipm;

import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.com.model.Category;
import ra.com.model.Seed;
import ra.com.repository.CategoryRepo;

import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
@Repository
public class CategoryIpl implements CategoryRepo {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Category> findAll() {
        return entityManager.createQuery("from Category ", Category.class).getResultList();
    }
}
