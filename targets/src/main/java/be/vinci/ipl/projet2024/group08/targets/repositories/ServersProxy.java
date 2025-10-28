package be.vinci.ipl.projet2024.group08.targets.repositories;

import be.vinci.ipl.projet2024.group08.targets.models.Server;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign client interface for interacting with the mock-servers service.
 * Provides methods to delete servers by target ID, get servers by target ID, and get a server by its ID.
 */
@Repository
@FeignClient(name = "servers")
public interface ServersProxy {

  /**
   * Deletes servers associated with a specific target ID.
   *
   * @param targetId the ID of the target whose servers are to be deleted
   * @return a ResponseEntity with HTTP status NO_CONTENT if the deletion is successful
   */
  @DeleteMapping("/servers/target/{targetId}")
  ResponseEntity<Void> deleteServersByTargetId(@PathVariable int targetId);

  /**
   * Retrieves a list of servers associated with a specific target ID.
   *
   * @param targetId the ID of the target whose servers are to be retrieved
   * @return a ResponseEntity containing a list of Server objects and HTTP status OK if the retrieval is successful
   */
  @GetMapping("/servers/target/{targetId}")
  ResponseEntity<List<Server>> getServersByTargetId(@PathVariable int targetId);

  /**
   * Retrieves a server by its ID.
   *
   * @param serverId the ID of the server to retrieve
   * @return a ResponseEntity containing the Server object and HTTP status OK if the retrieval is successful
   */
  @GetMapping("/servers/{serverId}")
  ResponseEntity<Server> getServerById(@PathVariable int serverId);
}
