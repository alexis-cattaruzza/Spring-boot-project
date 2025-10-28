package be.vinci.ipl.projet2024.group08.mocktargets.controller;

import be.vinci.ipl.projet2024.group08.mocktargets.model.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;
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
public class mockTargetController {

  // Hardcoded list of targets for demonstration
  private final List<Target> targets = new ArrayList<>();
  private final AtomicInteger counter = new AtomicInteger(3);

  public mockTargetController() {
    // Initialize with some hardcoded values
    targets.add(new Target(1, "Tech Corp", "techcorp.com", "New York", 500, 20, 1000000.0));
    targets.add(new Target(2, "Health Solutions", "healthsolutions.io", "San Francisco", 300, 15, 500000.0));
    targets.add(new Target(3, "Edu Innovate", "eduinnovate.edu", "Boston", 150, 10, 250000.0));
  }

  @GetMapping
  public ResponseEntity<List<Target>> getAllTargets(
      @RequestParam(required = false) Integer minServers,
      @RequestParam(required = false) Double minRevenue) {

    // Apply filters if query parameters are present
    List<Target> filteredTargets = targets.stream()
        .filter(target -> (minServers == null || target.getServers() >= minServers))
        .filter(target -> (minRevenue == null || target.getRevenue() >= minRevenue))
        .collect(Collectors.toList());

    return new ResponseEntity<>(filteredTargets, HttpStatus.OK);
  }

  @PostMapping
  public ResponseEntity<Void> createTarget(@RequestBody Target newTarget) {
    // Validate input data
    if (checkTargetField(newTarget)) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    // Auto-generate ID and set initial servers count to zero
    newTarget.setId(counter.incrementAndGet());
    newTarget.setServers(0);

    // Add to the list
    targets.add(newTarget);

    // Return created target with 201 status
    return new ResponseEntity<>(HttpStatus.CREATED);
  }

  @GetMapping("/{targetId}")
  public ResponseEntity<Target> getTargetById(@PathVariable int targetId) {
    // Find the target by ID
    Optional<Target> target = targets.stream()
        .filter(t -> t.getId() == targetId)
        .findFirst();

    // Check if target exists
    if (target.isPresent()) {
      return new ResponseEntity<>(target.get(), HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @PutMapping("/{targetId}")
  public ResponseEntity<Void> updateTarget(@PathVariable int targetId, @RequestBody Target updatedTarget) {

    // Validate if the updated target has all required fields
    if (checkTargetField(updatedTarget)) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    // Find the target by ID
    Optional<Target> existingTargetOptional = targets.stream()
        .filter(t -> t.getId() == targetId)
        .findFirst();

    // Check if the target exists
    if (existingTargetOptional.isPresent()) {
      Target existingTarget = existingTargetOptional.get();

      // Update the other fields of the target
      existingTarget.setCompanyName(updatedTarget.getCompanyName());
      existingTarget.setDomain(updatedTarget.getDomain());
      existingTarget.setLocation(updatedTarget.getLocation());
      existingTarget.setEmployees(updatedTarget.getEmployees());
      existingTarget.setRevenue(updatedTarget.getRevenue());

      return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Target updated successfully
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND); // Target not found
    }
  }

  @DeleteMapping("/{targetId}")
  public ResponseEntity<Void> deleteTarget(@PathVariable int targetId) {
    // Find the target by ID
    Optional<Target> targetToDelete = targets.stream()
        .filter(t -> t.getId() == targetId)
        .findFirst();

    // Check if target exists
    if (targetToDelete.isPresent()) {
      // Delete the target
      targets.remove(targetToDelete.get());
      //return 204, delete successfully
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    } else {
      // If no target is found, return 404 Not Found
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @PatchMapping("/{targetId}/increase-servers")
  public ResponseEntity<Void> increaseServers(@PathVariable int targetId) {
    // Find the target by ID
    Optional<Target> targetToUpdate = targets.stream()
        .filter(t -> t.getId() == targetId)
        .findFirst();

    // Check if the target exists
    if (targetToUpdate.isPresent()) {
      Target target = targetToUpdate.get();
      // Increase the number of servers
      target.setServers(target.getServers() + 1); // Increment by 1, modify if needed

      // Return 204 No Content, indicating the operation was successful
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
  }

  @PatchMapping("/{targetId}/decrease-servers")
  public ResponseEntity<Void> decreaseServers(@PathVariable int targetId) {
    // Find the target by ID
    Optional<Target> targetToUpdate = targets.stream()
        .filter(t -> t.getId() == targetId)
        .findFirst();

    // Check if the target exists
    if (targetToUpdate.isPresent()) {
      Target target = targetToUpdate.get();

      // Return 204 No Content, indicating the operation was successful
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    } else {
      // If no target is found, return 404 Not Found
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @GetMapping("/colocated")
  public ResponseEntity<List<Map<String, Object>>> getColocatedTargetsMock() {
    // Simulation des données co-localisées
    List<Map<String, Object>> colocatedTargets = new ArrayList<>();

    // Exemple de serveur mutualisé avec plusieurs cibles
    Map<String, Object> server1 = new HashMap<>();
    server1.put("serverIp", "192.168.1.1");
    server1.put("targets", Arrays.asList(
        new Target(54321, "CyberCorp", "cybercorp.com", "Paris, France", 500, 10, 1000000.00),
        new Target(98765, "OtherCorp", "othercorp.com", "Paris, France", 20, 2, 100000.00)
    ));

    // Ajout du premier serveur mutualisé à la liste
    colocatedTargets.add(server1);

    // Exemple d'un autre serveur avec des cibles co-localisées
    Map<String, Object> server2 = new HashMap<>();
    server2.put("serverIp", "192.168.1.2");
    server2.put("targets", Arrays.asList(
        new Target(22222, "SharedCorp", "sharedcorp.com", "Brussels, Belgium", 100, 3, 500000.00),
        new Target(33333, "JointCorp", "jointcorp.com", "Brussels, Belgium", 150, 5, 750000.00)
    ));

    // Ajout du second serveur mutualisé à la liste
    colocatedTargets.add(server2);

    // Renvoie la liste des serveurs mutualisés avec leurs cibles associées
    return new ResponseEntity<>(colocatedTargets, HttpStatus.NO_CONTENT);
  }

  private boolean checkTargetField(
      @RequestBody Target updatedTarget) {
    return updatedTarget.getCompanyName() == null || updatedTarget.getCompanyName().isEmpty() ||
        updatedTarget.getDomain() == null || updatedTarget.getDomain().isEmpty() ||
        updatedTarget.getLocation() == null || updatedTarget.getLocation().isEmpty() ||
        updatedTarget.getEmployees() <= 0 || updatedTarget.getRevenue() <= 0;
  }

}
