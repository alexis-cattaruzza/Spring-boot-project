package be.vinci.ipl.projet2024.group08.Proxy;

import be.vinci.ipl.projet2024.group08.Models.Target;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Repository
@FeignClient(name = "target")
public interface TargetProxy {

    @GetMapping("/target")
    ResponseEntity<List<Target>> getAllTargets(@RequestParam(required = false) Integer minServers, @RequestParam(required = false) Double minRevenue);

    @PostMapping("/target")
    ResponseEntity<Void> createTarget(@RequestBody Target newTarget);

    @GetMapping("/targets/{targetId}")
    ResponseEntity<Target> getTargetById(@PathVariable int targetId);

    @PutMapping("/targets/{targetId}")
    ResponseEntity<Void> updateTarget(@PathVariable int targetId, @RequestBody Target updatedTarget);

    @DeleteMapping("/targets/{targetId}")
    ResponseEntity<Void> deleteTarget(@PathVariable int targetId);

    @GetMapping("/targets/colocated")
    ResponseEntity<List<Map<String, Object>>> getColocatedTargets();
}
