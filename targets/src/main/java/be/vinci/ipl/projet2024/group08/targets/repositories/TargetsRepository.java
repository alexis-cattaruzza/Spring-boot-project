package be.vinci.ipl.projet2024.group08.targets.repositories;

import be.vinci.ipl.projet2024.group08.targets.models.Target;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Target entities.
 * Extends CrudRepository to provide basic CRUD operations.
 */
@Repository
public interface TargetsRepository extends CrudRepository<Target, Long> {

  /**
   * Custom query to find targets with a minimum number of servers and a minimum revenue.
   *
   * @param servers the minimum number of servers
   * @param revenue the minimum revenue
   * @return an iterable collection of Target objects that meet the criteria
   */
  @Query("SELECT t FROM target t WHERE t.servers >= :servers AND t.revenue >= :revenue")
  Iterable<Target> findWithFilter(int servers, double revenue);

  /**
   * Finds a target by its ID.
   *
   * @param id the ID of the target to retrieve
   * @return an Optional containing the Target object if found, otherwise an empty Optional
   */
  Optional<Target> findById(int id);
}
