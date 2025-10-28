package be.vinci.ipl.projet2024.group08.Proxy;

import be.vinci.ipl.projet2024.group08.Models.Server;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Repository
@FeignClient(name = "server")
public interface ServerProxy {

    @GetMapping("/targets/{targetId}/servers")
    ResponseEntity<List<Server>> getServersByTarget(@PathVariable Integer targetId);

    @PostMapping("/servers")
    ResponseEntity<Server> createOne(@RequestBody Server server);

    @GetMapping("/servers/{serverId}")
    ResponseEntity<Server> getOne(@PathVariable Integer serverId);

    @PutMapping("/servers/{serverId}")
    ResponseEntity<Void> updateOne(@PathVariable Integer serverId, @RequestBody Server updatedServer);

    @DeleteMapping("/servers/{serverId}")
    ResponseEntity<Void> deleteOne(@PathVariable Integer serverId);

    @PatchMapping("/servers/{serverId}/validate")
    ResponseEntity<Void> validateOne(@PathVariable Integer serverId);
}
