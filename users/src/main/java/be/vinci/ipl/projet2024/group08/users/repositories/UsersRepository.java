package be.vinci.ipl.projet2024.group08.users.repositories;

import be.vinci.ipl.projet2024.group08.users.models.User;
import org.springframework.data.repository.CrudRepository;

public interface UsersRepository extends CrudRepository<User, Integer> {

  User findUserByEmail(String email);
}
