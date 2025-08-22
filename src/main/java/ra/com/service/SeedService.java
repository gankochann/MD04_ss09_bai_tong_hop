package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.com.model.Seed;
import ra.com.repository.ipm.SeedIpm;

import javax.transaction.Transactional;
import java.util.List;
@Service
public class SeedService {

    @Autowired
    private SeedIpm seedIpm;

    @Transactional
    public List<Seed> findAll(int page , int size){
        return seedIpm.findAll(page, size);
    }

    @Transactional
    public Seed findById(long id){
        return seedIpm.findById(id);
    }

    @Transactional
   public boolean save(Seed seed){
        return seedIpm.addSeed(seed);
    }

    @Transactional
    public boolean update(Seed seed){
        return seedIpm.updateSeed(seed);
    }

    @Transactional
    public boolean delete(long id){
        return seedIpm.deleteSeed(id);
    }


    @Transactional
    public List<Seed> findAllSearchName(String name) {
        return seedIpm.findAllName(name);
    }

    @Transactional
    public Long countTotalSeed(){
        return seedIpm.countTotalSeed();
    }

    @Transactional
    public List<Seed> findAllAndSearch(String  name, int page, int size){
        if( name == null || name.isEmpty()){
            return seedIpm.findAll(page, size);
        }else {
            return seedIpm.findAllAndSearch(name,page, size);
        }
    }

    @Transactional
    public Long countTotalSeedAndSearch(String  name){
        if( name == null || name.isEmpty()){
            return seedIpm.countTotalSeed();
        }else {
            return seedIpm.countTotalSeedAndSearch(name);
        }
    }
}
