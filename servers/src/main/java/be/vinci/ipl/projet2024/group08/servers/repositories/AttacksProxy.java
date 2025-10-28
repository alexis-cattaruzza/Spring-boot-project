package be.vinci.ipl.projet2024.group08.servers.repositories;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Repository
@FeignClient(name = "attacks")
public interface AttacksProxy {
  @DeleteMapping("/attacks/server/{serverId}")
  ResponseEntity<Void> deleteAttacksByServer(@PathVariable int serverId);
}
