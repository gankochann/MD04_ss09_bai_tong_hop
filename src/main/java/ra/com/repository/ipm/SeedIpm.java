package ra.com.repository.ipm;

import org.springframework.stereotype.Repository;
import ra.com.model.Seed;
import ra.com.repository.SeedRepo;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Repository
public class SeedIpm implements SeedRepo {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Seed> findAll(int page , int size) {
        int offSet = (page - 1) * size;
        return entityManager.createQuery("from Seed ", Seed.class).setFirstResult(offSet).setMaxResults(size).getResultList();
    }

    @Override
    public Seed findById(long id) {
        return entityManager.createQuery("from Seed s where s.id = :id",
                Seed.class).setParameter("id",id).getSingleResult();
    }

    @Override
    public boolean addSeed(Seed seed) {
        try {
            entityManager.persist(seed);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updateSeed(Seed seed) {
        try {
            entityManager.merge(seed);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteSeed(long id) {
        try {
            Seed seed = findById(id);
            entityManager.remove(seed);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Seed> findAllName(String name) {
        return entityManager.createQuery("from Seed where seedName like concat('%', :name , '%')",Seed.class)
                .setParameter("name",name ).getResultList();
    }

    @Override
    public long countTotalSeed() {
        return entityManager.createQuery("select count (s) from Seed s ", Long.class).getSingleResult();
    }

    @Override
    public List<Seed> findAllAndSearch(String name, int page, int size) {
        int offSet = (page - 1) * size;
        return entityManager.createQuery("from Seed where seedName like concat('%', :name , '%')",Seed.class)
                .setParameter("name",name ).setFirstResult(offSet).setMaxResults(size).getResultList();
    }

    @Override
    public Long countTotalSeedAndSearch(String name) {
        return entityManager.createQuery("select count (s) from Seed s where seedName like concat('%',:name , '%')", Long.class).setParameter("name" , name).getSingleResult();
    }
}
