package be.vinci.ipl.projet2024.group08.users.repositories;


import be.vinci.ipl.projet2024.group08.users.models.Credentials;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Repository
@FeignClient(name = "authentication")
public interface AuthenticationProxy {
  @PostMapping("/auth/register")
  ResponseEntity<Void> register(@RequestBody Credentials credentials);

  @DeleteMapping("/auth/delete")
  ResponseEntity<Void> delete(@RequestBody String email);
}
