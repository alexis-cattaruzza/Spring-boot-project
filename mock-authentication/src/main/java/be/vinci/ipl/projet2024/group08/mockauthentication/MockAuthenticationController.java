package be.vinci.ipl.projet2024.group08.mockauthentication;

import be.vinci.ipl.projet2024.group08.mockauthentication.models.ChangePassword;
import be.vinci.ipl.projet2024.group08.mockauthentication.models.UnsafeCredentials;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MockAuthenticationController {
  private final static String validToken = "ValidToken";
  private final static String validEmail = "ValidEmail";

  @PostMapping("/auth/register")
  public ResponseEntity<Void> register(@RequestBody UnsafeCredentials credentials) {
    if (credentials.invalid())
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    if (credentials.getEmail().equals(validEmail) && credentials.getPassword().equals("ValidPassword"))
      return new ResponseEntity<>(HttpStatus.CREATED);

    return new ResponseEntity<>(HttpStatus.CONFLICT);
  }

  @PostMapping("/auth/login")
  public ResponseEntity<String> login(@RequestBody UnsafeCredentials credentials) {
    if (credentials.invalid()) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    if (credentials.getEmail().equals(validEmail) && credentials.getPassword().equals("ValidPassword"))
      return new ResponseEntity<>(validToken, HttpStatus.OK);

    return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
  }

  @PostMapping("/auth/verify-token")
  public ResponseEntity<String> verify(@RequestBody String token) {
    if (token == null) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    if (token.equals(validToken))
      return new ResponseEntity<>(validEmail, HttpStatus.OK);

    return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
  }

  @PatchMapping("/auth/change-password")
  public ResponseEntity<Void> changePassword(@RequestBody ChangePassword changePassword) {
    if (changePassword.invalid()) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    if (changePassword.getEmail().equals(validEmail)
        && changePassword.getOldPassword().equals("ValidPassword")
        && changePassword.getNewPassword().equals("ValidPassword"))
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
  }

  @DeleteMapping("/auth/delete")
  public ResponseEntity<Void> delete(@RequestBody String email) {
    if (email == null) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    if (email.equals(validEmail))
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
  }

}
