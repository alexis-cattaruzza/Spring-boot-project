package be.vinci.ipl.projet2024.group08.authentication;

import be.vinci.ipl.projet2024.group08.authentication.models.ChangePassword;
import be.vinci.ipl.projet2024.group08.authentication.models.SafeCredentials;
import be.vinci.ipl.projet2024.group08.authentication.models.UnsafeCredentials;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

  private final AuthenticationRepository repository;
  private final Algorithm jwtAlgorithm;
  private final JWTVerifier jwtVerifier;

  public AuthenticationService(AuthenticationRepository repository, AuthenticationProperties properties) {
    this.repository = repository;
    this.jwtAlgorithm = Algorithm.HMAC512(properties.getSecret());
    this.jwtVerifier = JWT.require(this.jwtAlgorithm).withIssuer("auth0").build();
  }

  public boolean createOne(UnsafeCredentials unsafeCredentials) {
    if (repository.existsById(unsafeCredentials.getEmail())) return false;

    String hashedPassword = BCrypt.hashpw(unsafeCredentials.getPassword(), BCrypt.gensalt());
    repository.save(unsafeCredentials.makeSafe(hashedPassword));
    return true;
  }

  public String connect(UnsafeCredentials unsafeCredentials) {
    SafeCredentials safeCredentials = repository.findById(unsafeCredentials.getEmail()).orElse(null);
    if (safeCredentials == null) return null;

    if (!BCrypt.checkpw(unsafeCredentials.getPassword(), safeCredentials.getHashedPassword())) return null;
    return JWT.create().withIssuer("auth0").withClaim("email", safeCredentials.getEmail()).sign(jwtAlgorithm);
  }

  public String verify(String token) {
    try {
      String email = jwtVerifier.verify(token).getClaim("email").asString();
      if (!repository.existsById(email)) return null;
      return email;
    } catch (JWTVerificationException e) {
      return null;
    }
  }

  public boolean modifyOne(ChangePassword changePassword) {
    SafeCredentials safeCredentials = repository.findById(changePassword.getEmail()).orElse(null);
    if (safeCredentials == null) return false;

    if (!BCrypt.checkpw(changePassword.getOldPassword(), safeCredentials.getHashedPassword())) return false;
    String hashedPassword = BCrypt.hashpw(changePassword.getNewPassword(), BCrypt.gensalt());
    safeCredentials.setHashedPassword(hashedPassword);
    repository.save(safeCredentials);
    return true;
  }

  public boolean deleteOne(String email) {
    if (!repository.existsById(email)) return false;
    repository.deleteById(email);
    return true;
  }

}
