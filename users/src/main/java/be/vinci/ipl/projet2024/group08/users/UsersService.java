package be.vinci.ipl.projet2024.group08.users;

import be.vinci.ipl.projet2024.group08.users.models.User;
import be.vinci.ipl.projet2024.group08.users.models.User.Role;
import be.vinci.ipl.projet2024.group08.users.models.UserUnSafe;
import be.vinci.ipl.projet2024.group08.users.repositories.AuthenticationProxy;
import be.vinci.ipl.projet2024.group08.users.repositories.ExploitsProxy;
import be.vinci.ipl.projet2024.group08.users.repositories.UsersRepository;
import feign.FeignException;
import org.springframework.stereotype.Service;

@Service
public class UsersService {

  private final UsersRepository usersRepository;
  private final AuthenticationProxy authenticationProxy;
  private final ExploitsProxy exploitsProxy;

  /**
   * Constructor
   * @param usersRepository the user repository
   * @param authenticationProxy the authentication proxy
   * @param exploitsProxy the exploits proxy
   */
  public UsersService(UsersRepository usersRepository, AuthenticationProxy authenticationProxy,
      ExploitsProxy exploitsProxy) {
    this.usersRepository = usersRepository;
    this.authenticationProxy = authenticationProxy;
    this.exploitsProxy = exploitsProxy;
  }

  /**
   * Get a user by email
   * @param email the email of the user
   * @return the user
   */
  public User getUserByEmail(String email) {
    return  usersRepository.findUserByEmail(email);
  }

  /**
   * Create a user
   * @param userUnSafe the user to create
   * @return the created user
   */
  public User createUser(UserUnSafe userUnSafe) {
    try {
      authenticationProxy.register(userUnSafe.toCrdentials());
    }catch (FeignException.FeignClientException ignored){
      return null;
    }

    User user = userUnSafe.toUser();
    user.setRole(Role.USER);
    return usersRepository.save(user);

  }

  /**
   * Get a user by id
   * @param id the id of the user
   * @return the user
   */
  public User getUserById(int id) {
    return usersRepository.findById(id).orElse(null);
  }


  /**
   * Delete a user
   * @param id the user id
   * @return id the user as been deleted
   */
  public boolean deleteUser(int id) {

    User user = getUserById(id);
    if (user == null) {
      return false;
    }

    try {
      authenticationProxy.delete(user.getEmail());
      exploitsProxy.deleteByAuthorId(id);
    } catch (FeignException.FeignClientException ignored) {
      return false;
    }
    usersRepository.deleteById(id);
    return true;
  }

  /**
   * Update the username
   * @param userId the user id
   * @param name the new name
   * @return if username as been updated
   */
  public boolean updateUserName(int userId, String name) {
    User user = getUserById(userId);
    if (user == null) {
      return false;
    }
    user.setName(name);
    usersRepository.save(user);
    return true;
  }
  /**
   * Update the user role
   * @param userId the user id
   * @param role the new role
   * @return if user role as been updated
   */
  public boolean updateUserRole(int userId, Role role) {
    User user = getUserById(userId);
    if (user == null) {
      return false;
    }
    user.setRole(role);
    usersRepository.save(user);
    return true;
  }
}
