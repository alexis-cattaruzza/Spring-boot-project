package be.vinci.ipl.projet2024.group08.servers.repositories;

import be.vinci.ipl.projet2024.group08.servers.models.Target;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Repository
@FeignClient(name = "targets")
public interface TargetsProxy {
  @GetMapping("/targets/{targetId}")
  Target getTargetById(@PathVariable int targetId);

  @PatchMapping("/targets/{targetId}/decrease-servers")
  ResponseEntity<Void> decreaseServers(@PathVariable int targetId);
}