package be.vinci.ipl.projet2024.group08.targets.repositories;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign client interface for interacting with the mock-attacks service.
 * Provides a method to delete attacks associated with a specific target ID.
 */
@Repository
@FeignClient(name = "attacks")
public interface AttacksProxy {

  /**
   * Deletes attacks associated with a specific target ID.
   *
   * @param targetId the ID of the target whose attacks are to be deleted
   * @return a ResponseEntity with HTTP status NO_CONTENT if the deletion is successful
   */
  @DeleteMapping("/attacks/target/{targetId}")
  ResponseEntity<Void> deleteAttacksByTargetId(@PathVariable int targetId);
}
