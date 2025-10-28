package be.vinci.ipl.projet2024.group08.authentication;

import be.vinci.ipl.projet2024.group08.authentication.models.ChangePassword;
import be.vinci.ipl.projet2024.group08.authentication.models.UnsafeCredentials;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthenticationController {

  private final AuthenticationService service;

  public AuthenticationController(AuthenticationService service) {
    this.service = service;
  }

  @PostMapping("/auth/register")
  public ResponseEntity<Void> register(@RequestBody UnsafeCredentials unsafeCredentials) {
    if (unsafeCredentials.invalid()) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    boolean created = service.createOne(unsafeCredentials);
    if (!created) return new ResponseEntity<>(HttpStatus.CONFLICT);

    return new ResponseEntity<>(HttpStatus.CREATED);
  }

  @PostMapping("/auth/login")
  public ResponseEntity<String> login(@RequestBody UnsafeCredentials credentials) {
    if (credentials.invalid()) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    String token =  service.connect(credentials);
    if (token == null) return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);

    return new ResponseEntity<>(token, HttpStatus.OK);
  }

  @PostMapping("/auth/verify-token")
  public ResponseEntity<String> verify(@RequestBody String token) {
    if (token == null || token.isEmpty()) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    String email = service.verify(token);
    if (email == null) return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    return new ResponseEntity<>(email, HttpStatus.OK);
  }

  @PatchMapping("/auth/change-password")
  public ResponseEntity<Void> changePassword(@RequestBody ChangePassword changePassword) {
    if (changePassword.invalid()) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    if (!service.modifyOne(changePassword)) return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

  @DeleteMapping("/auth/delete")
  public ResponseEntity<Void> delete(@RequestBody String email) {
    if (email == null || email.isEmpty()) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    if (!service.deleteOne(email)) return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

}
