package be.vinci.ipl.projet2024.group08.targets;

import be.vinci.ipl.projet2024.group08.targets.models.Target;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/targets")
public class TargetsController {
  private final TargetsService targetsService;

  public TargetsController(TargetsService targetsService) {
    this.targetsService = targetsService;
  }

  @GetMapping
  public Iterable<Target> getAllTargets(@RequestParam(value = "minServers", required = false, defaultValue = "0") int minServers,
                                        @RequestParam(value = "minRevenue", required = false, defaultValue = "0.0") double minRevenue){
    return targetsService.getAllTargets(minServers, minRevenue);
  }

  @PostMapping
  public ResponseEntity<Target> createTarget(@RequestBody Target target) {
    if (!target.valid()){
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    Target createdTarget = targetsService.createTarget(target);

    return new ResponseEntity<>(createdTarget, HttpStatus.CREATED);
  }

  @GetMapping("/{targetId}")
  public ResponseEntity<Target> getTargetById(@PathVariable int targetId) {
    Optional<Target> target = targetsService.getTargetById(targetId);
    return target.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
        .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
  }

  @PutMapping("/{targetId}")
  public ResponseEntity<Void> updateTarget(@PathVariable int targetId, @RequestBody Target updatedTarget) {
    if (!updatedTarget.valid()){
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    try {
      targetsService.updateTarget(targetId, updatedTarget);
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    } catch (IllegalArgumentException e) {
      if (e.getMessage().equals("Target not found")) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
      } else if (e.getMessage().equals("ID and servers cannot be modified")) {
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
      }
      return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  @DeleteMapping("/{targetId}")
  public ResponseEntity<Void> deleteTarget(@PathVariable int targetId) {
    try {
      targetsService.deleteTarget(targetId);
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    } catch (IllegalArgumentException e) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @PatchMapping("/{targetId}/increase-servers")
  public ResponseEntity<Void> increaseServers(@PathVariable int targetId) {
    try {
      targetsService.increaseServers(targetId);
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    } catch (IllegalArgumentException e) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @PatchMapping("/{targetId}/decrease-servers")
  public ResponseEntity<Void> decreaseServers(@PathVariable int targetId) {
    try {
      targetsService.decreaseServers(targetId);
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    } catch (IllegalArgumentException e) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @GetMapping("/colocated")
  public ResponseEntity<Map<String,List<Target>>> getColocatedTargets() {
    try {
      Map<String,List<Target>> colocatedTargets = targetsService.getColocatedTargets();
      return new ResponseEntity<>(colocatedTargets, HttpStatus.OK);
    } catch (IllegalArgumentException e) {
      return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

}
