package be.vinci.ipl.projet2024.group08.mockservers;

import be.vinci.ipl.projet2024.group08.mockservers.enums.ServerType;
import be.vinci.ipl.projet2024.group08.mockservers.models.Server;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class MockServersController {

  private static int nextId = 1;

  @PostMapping("/servers")
  public ResponseEntity<Server> createOne(@RequestBody Server server) {
    if (server.invalid()) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    server.setId(nextId++);
    server.setValidated(false);

    return new ResponseEntity<>(server, HttpStatus.CREATED);
  }

  @GetMapping("/servers/{serverId}")
  public ResponseEntity<Server> getOne(@PathVariable Integer serverId) {
    if (serverId.equals(200)) return new ResponseEntity<>(new Server(serverId, "ipAdress", 1, ServerType.WEB, "technology", false), HttpStatus.OK);
    if (serverId.equals(404)) return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
  }

  @PutMapping("/servers/{serverId}")
  public ResponseEntity<Void> updateOne(@PathVariable Integer serverId, @RequestBody Server updatedServer) {
    if (serverId == 204) return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    if (serverId == 404) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    if (serverId == 400) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
  }

  @DeleteMapping("/servers/{serverId}")
  public ResponseEntity<Void> deleteOne(@PathVariable Integer serverId) {
    if (serverId == 204) return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    if (serverId == 404) return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
  }

  @PatchMapping("/servers/{serverId}/validate")
  public ResponseEntity<Void> validateOne(@PathVariable Integer serverId) {
    if (serverId == 204) return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    if (serverId == 400) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    if (serverId == 404) return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
  }

  @GetMapping("/servers/target/{targetId}")
  public ResponseEntity<List<Server>> getServersByTarget(@PathVariable Integer targetId) {
    List<Server> servers = new ArrayList<>();

    servers.add(new Server(1, "ipAdress1", targetId, ServerType.WEB, "technology", false));
    servers.add(new Server(2, "ipAdress1", targetId, ServerType.WEB, "technology", false));
    servers.add(new Server(3, "ipAdress2", targetId, ServerType.WEB, "technology", false));
    servers.add(new Server(4, "ipAdress3", targetId, ServerType.WEB, "technology", false));
    servers.add(new Server(5, "ipAdress3", targetId, ServerType.WEB, "technology", false));

    return new ResponseEntity<>(servers, HttpStatus.OK);
  }

  @DeleteMapping("/servers/target/{targetId}")
  public ResponseEntity<Void> deleteServersByTarget(@PathVariable Integer targetId) {
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

}
