package be.vinci.ipl.projet2024.group08.servers.repositories;

import be.vinci.ipl.projet2024.group08.servers.models.Server;
import jakarta.transaction.Transactional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServersRepository extends CrudRepository<Server, Integer> {
  Iterable<Server> findAllByTargetId(Integer targetId);
  @Transactional
  void deleteAllByTargetId(Integer targetId);
}