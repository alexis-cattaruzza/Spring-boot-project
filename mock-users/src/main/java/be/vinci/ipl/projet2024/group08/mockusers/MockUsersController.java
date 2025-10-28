package be.vinci.ipl.projet2024.group08.mockusers;

import be.vinci.ipl.projet2024.group08.mockusers.models.User;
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
public class MockUsersController {

  // Si int en paramètre --> code de retour
  // si pas de paramètre alors c'est email  --> code de retour


  @GetMapping("/users")
  public ResponseEntity<User> findOneByEmail(@RequestParam String email){
    if(email.equals("200")) {
      return new ResponseEntity<>(new User(200, "user", email, "role"), HttpStatus.OK);
    }
    if(email.equals("400")){
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    if(email.equals("404")) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
  }

  @PostMapping("/users")
  public ResponseEntity<User> createOne(@RequestBody User user){
    if(user.getId() == 201){
      return new ResponseEntity<>(new User(201, "name", "email", "password"), HttpStatus.CREATED);
    }
    if(user.getId() == 400){
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    if(user.getId() == 409) {
      return new ResponseEntity<>(HttpStatus.CONFLICT);
    }

    return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
  }


  @GetMapping("/users/{userId}")
    public ResponseEntity<User> getOne(@PathVariable int userId){
    if(userId == 200) {
      return new ResponseEntity<>(new User(200, "user", "email", "role"), HttpStatus.OK);
    }
    if(userId == 404) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
  }

  @DeleteMapping("/users/{userId}")
  public ResponseEntity<Void> deleteOne(@PathVariable int userId){
    if(userId == 204) {
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    if(userId == 404) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
  }


  @PatchMapping("/users/{userId}/validate")
  public ResponseEntity<Void> patchOneForName(@PathVariable int userId, @RequestBody String name){
    if(userId == 204) {
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    if(userId == 400) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    if(userId == 404){
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
  }

  @PatchMapping("/users/{userId}/role")
  public ResponseEntity<Void> patchOneForRole(@PathVariable int userId, @RequestBody String role){
    if(userId == 204) {
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    if(userId == 400) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    if(userId == 404){
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
  }
}
