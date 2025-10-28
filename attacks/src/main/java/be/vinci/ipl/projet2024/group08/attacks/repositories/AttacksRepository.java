package be.vinci.ipl.projet2024.group08.attacks.repositories;

import be.vinci.ipl.projet2024.group08.attacks.models.Attack;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttacksRepository extends CrudRepository<Attack, Integer> {

    Iterable<Attack> findAllByTargetId(int targetId);

    Iterable<Attack> findAllByExploitId(int exploitId);

    Iterable<Attack> findAllByServerId(int serverId);

}