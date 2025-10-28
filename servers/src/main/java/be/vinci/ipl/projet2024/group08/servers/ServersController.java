package be.vinci.ipl.projet2024.group08.servers;

import be.vinci.ipl.projet2024.group08.servers.models.Server;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServersController {

  private final ServersService serversService;

  public ServersController(ServersService serversService) {
    this.serversService = serversService;
  }

  @PostMapping("/servers")
  public ResponseEntity<Server> createOne(@RequestBody Server server) {
    if (server.invalid()) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    Server serverCreated = serversService.createOne(server);
    if (serverCreated == null) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    return new ResponseEntity<>(serverCreated, HttpStatus.CREATED);
  }

  @GetMapping("/servers/{serverId}")
  public ResponseEntity<Server> getOne(@PathVariable Integer serverId) {
    Server server = serversService.getOne(serverId);
    if (server == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    return new ResponseEntity<>(server, HttpStatus.OK);
  }

  @PutMapping("/servers/{serverId}")
  public ResponseEntity<Void> updateOne(@PathVariable Integer serverId, @RequestBody Server updatedServer) {
    if (updatedServer.invalid()) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    Server oldServer = serversService.getOne(serverId);
    if(oldServer == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    if (!serversService.updateOne(oldServer, updatedServer)) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

  @DeleteMapping("/servers/{serverId}")
  public ResponseEntity<Void> deleteOne(@PathVariable Integer serverId) {
    if (!serversService.deleteOne(serverId)) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

  @PatchMapping("/servers/{serverId}/validate")
  public ResponseEntity<Void> validateOne(@PathVariable Integer serverId) {
    Server server = serversService.getOne(serverId);
    if (server == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    if (!serversService.validateOne(server)) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

  @GetMapping("/servers/target/{targetId}")
  public Iterable<Server> getAllByTarget(@PathVariable Integer targetId) {
    return serversService.getAllByTargetId(targetId);
  }

  @DeleteMapping("/servers/target/{targetId}")
  public ResponseEntity<Void> deleteAllByTarget(@PathVariable Integer targetId) {
    serversService.deleteAllByTargetId(targetId);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

}
