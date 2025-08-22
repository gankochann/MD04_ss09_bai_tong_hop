package ra.com.repository;

import ra.com.model.Seed;

import java.util.List;

public interface SeedRepo {
    List<Seed> findAll(int page, int size);

    Seed findById(long id);

    boolean addSeed(Seed  seed);

    boolean updateSeed(Seed seed);

    boolean deleteSeed(long id);

    List<Seed> findAllName(String name);

    long countTotalSeed();

    List<Seed> findAllAndSearch(String name, int page, int size);

    Long countTotalSeedAndSearch(String name);

}
