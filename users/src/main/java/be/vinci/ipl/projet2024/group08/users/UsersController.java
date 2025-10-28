package be.vinci.ipl.projet2024.group08.users;

import be.vinci.ipl.projet2024.group08.users.models.User;
import be.vinci.ipl.projet2024.group08.users.models.User.Role;
import be.vinci.ipl.projet2024.group08.users.models.UserUnSafe;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsersController {

  private final UsersService usersService;

  public UsersController(UsersService usersService) {
    this.usersService = usersService;
  }

  @GetMapping("/users")
  public ResponseEntity<User> getOneUserByEmail(@RequestParam("email") String email) {
    if(email == null || email.isBlank()) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    User user = usersService.getUserByEmail(email);
    if(user != null) {
      return new ResponseEntity<>(user, HttpStatus.OK);
    }
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
  }

  @PostMapping("/users")
  public ResponseEntity<User> createUser(@RequestBody UserUnSafe user) {
    if(!user.isValid()){
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    if(usersService.getUserByEmail(user.getEmail()) != null) {
      return new ResponseEntity<>(HttpStatus.CONFLICT);
    }

    User newUser = usersService.createUser(user);
    if(newUser == null) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    return new ResponseEntity<>(newUser, HttpStatus.CREATED);
  }

  @GetMapping("/users/{userId}")
  public ResponseEntity<User> getOneUserById(@PathVariable int userId) {
    // rapid check to avoid useless request
    if(userId <= 0) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    User user = usersService.getUserById(userId);
    if (user != null) {
      return new ResponseEntity<>(user, HttpStatus.OK);
    }
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
  }

  @DeleteMapping("/users/{userId}")
  public ResponseEntity<Void> deleteUser(@PathVariable int userId) {
    // rapid check to avoid useless request
    if(userId <= 0) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    if (usersService.deleteUser(userId)) {
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
  }

  @PatchMapping("/users/{userId}/name")
  public ResponseEntity<Void> patchUserName(@PathVariable int userId, @RequestBody String name) {
    // rapid check to avoid useless request
    if(userId <= 0) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    if(name == null || name.isBlank()) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    if(!usersService.updateUserName(userId, name)) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

  @PatchMapping("/users/{userId}/role")
  public ResponseEntity<Void> patchUserRole(@PathVariable int userId, @RequestBody String role) {
    if(userId <= 0) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    if(role.isBlank()) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    try {
      Role realRole = Role.valueOf(role.toUpperCase());

      if(!usersService.updateUserRole(userId, realRole)) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
      }

    } catch (IllegalArgumentException e) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }
}
