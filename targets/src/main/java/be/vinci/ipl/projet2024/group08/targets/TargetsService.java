package be.vinci.ipl.projet2024.group08.targets;

import be.vinci.ipl.projet2024.group08.targets.models.Server;
import be.vinci.ipl.projet2024.group08.targets.models.Target;
import be.vinci.ipl.projet2024.group08.targets.repositories.AttacksProxy;
import be.vinci.ipl.projet2024.group08.targets.repositories.ServersProxy;
import be.vinci.ipl.projet2024.group08.targets.repositories.TargetsRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class TargetsService {

  private final TargetsRepository targetsRepository;
  private final AttacksProxy attacksProxy;
  private final ServersProxy serversProxy;

  /**
   * Constructor for TargetsService.
   *
   * @param targetsRepository the repository for Target entities
   * @param attacksProxy the proxy for Attack entities
   * @param serversProxy the proxy for Server entities
   */
  public TargetsService(TargetsRepository targetsRepository, AttacksProxy attacksProxy, ServersProxy serversProxy) {
    this.targetsRepository = targetsRepository;
    this.attacksProxy = attacksProxy;
    this.serversProxy = serversProxy;
  }

  /**
   * Retrieves all targets with optional filtering by minimum number of servers and minimum revenue.
   *
   * @param minServers the minimum number of servers
   * @param minRevenue the minimum revenue
   * @return an iterable collection of Target objects
   */
  public Iterable<Target> getAllTargets(int minServers, double minRevenue) {
    if(minServers != 0 && minRevenue != 0 )
      return targetsRepository.findWithFilter(minServers, minRevenue);
    return targetsRepository.findAll();
  }

  /**
   * Creates a new target.
   *
   * @param target the Target object to be created
   * @return the created Target object
   * @throws IllegalArgumentException if employees or revenue is less than or equal to zero
   */
  public Target createTarget(Target target) {
    if (target.getEmployees() <= 0 || target.getRevenue() <= 0) {
      throw new IllegalArgumentException("Employees and revenue must be greater than zero");
    }
    return targetsRepository.save(target);
  }

  /**
   * Retrieves a target by its ID.
   *
   * @param targetId the ID of the target to retrieve
   * @return an Optional containing the Target object if found, otherwise an empty Optional
   */
  public Optional<Target> getTargetById(int targetId) {
    return targetsRepository.findById(targetId);
  }

  /**
   * Updates an existing target.
   *
   * @param targetId the ID of the target to update
   * @param updatedTarget the Target object with updated information
   * @throws IllegalArgumentException if the target is not found or if ID and servers cannot be modified
   */
  public void updateTarget(int targetId, Target updatedTarget) {
    Optional<Target> targetOptional= targetsRepository.findById(targetId);
    if(targetOptional.isPresent()) {
      Target target = targetOptional.get();
      if (target.getId() != targetId || target.getServers() != updatedTarget.getServers()) {
        throw new IllegalArgumentException("ID and servers cannot be modified");
      }
      target.setCompanyName(updatedTarget.getCompanyName());
      target.setDomain(updatedTarget.getDomain());
      target.setLocation(updatedTarget.getLocation());
      target.setEmployees(updatedTarget.getEmployees());
      target.setRevenue(updatedTarget.getRevenue());
      targetsRepository.save(target);
      return;
    }
    throw new IllegalArgumentException("Target not found");
  }

  /**
   * Deletes a target by its ID.
   *
   * @param targetId the ID of the target to delete
   * @throws IllegalArgumentException if the target is not found
   */
  public void deleteTarget(int targetId) {
    Optional<Target> targetOptional = targetsRepository.findById(targetId);
    if (targetOptional.isPresent()) {
      Target target = targetOptional.get();
      // Delete associated servers
      serversProxy.deleteServersByTargetId(targetId);
      // Delete associated attacks
      attacksProxy.deleteAttacksByTargetId(targetId);
      // Delete the target
      targetsRepository.delete(target);
    } else {
      throw new IllegalArgumentException("Target not found");
    }
  }

  /**
   * Increases the number of servers for a target by its ID.
   *
   * @param targetId the ID of the target to increase servers for
   * @throws IllegalArgumentException if the target is not found
   */
  public void increaseServers(int targetId) {
    Optional<Target> targetOptional = targetsRepository.findById(targetId);
    if (targetOptional.isPresent()) {
      Target target = targetOptional.get();
      target.setServers(target.getServers() + 1);
      targetsRepository.save(target);
    } else {
      throw new IllegalArgumentException("Target not found");
    }
  }

  /**
   * Decreases the number of servers for a target by its ID.
   *
   * @param targetId the ID of the target to decrease servers for
   * @throws IllegalArgumentException if the target is not found
   */
  public void decreaseServers(int targetId) {
    Optional<Target> targetOptional = targetsRepository.findById(targetId);
    if (targetOptional.isPresent()) {
      Target target = targetOptional.get();
      target.setServers(target.getServers() - 1);
      targetsRepository.save(target);
    } else {
      throw new IllegalArgumentException("Target not found");
    }
  }

  /**
   * Retrieves a map of colocated targets grouped by server IP address.
   *
   * @return a map of server IP addresses to lists of colocated Target objects
   */
  public Map<String, List<Target>> getColocatedTargets() {
    Iterable<Target> targets = targetsRepository.findAll();
    Map<String, List<Target>> serverTargetsMap = new HashMap<>();
    for (Target target : targets) {
      ResponseEntity<List<Server>> serversResponse = serversProxy.getServersByTargetId(target.getId());
      if (serversResponse.getStatusCode().is2xxSuccessful()) {
        List<Server> servers = serversResponse.getBody();
        if (servers != null) {
          for (Server server : servers) {
            System.out.println("server: " + server);
            serverTargetsMap.computeIfAbsent(server.getIpAddress(), k -> new ArrayList<>()).add(target);
          }
        }
      }
    }

    // Filter out servers with less than 2 targets
    serverTargetsMap.entrySet().removeIf(entry -> entry.getValue().size() < 2);

    return serverTargetsMap;
  }

}
