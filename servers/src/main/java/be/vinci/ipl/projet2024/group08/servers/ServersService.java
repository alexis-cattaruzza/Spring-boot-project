package be.vinci.ipl.projet2024.group08.servers;

import be.vinci.ipl.projet2024.group08.servers.models.Server;
import be.vinci.ipl.projet2024.group08.servers.repositories.AttacksProxy;
import be.vinci.ipl.projet2024.group08.servers.repositories.ServersRepository;
import be.vinci.ipl.projet2024.group08.servers.repositories.TargetsProxy;
import feign.FeignException;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class ServersService {

  private final ServersRepository repository;
  private final TargetsProxy targetsProxy;
  private final AttacksProxy attacksProxy;

  public ServersService(ServersRepository repository, TargetsProxy targetsProxy, AttacksProxy attacksProxy) {
    this.repository = repository;
    this.targetsProxy = targetsProxy;
    this.attacksProxy = attacksProxy;
  }

  public Server createOne(Server server) {
    try {
      targetsProxy.getTargetById(server.getTargetId());
    }catch (FeignException.FeignClientException ignored){
      return null;
    }

    return repository.save(server);
  }

  public Server getOne(Integer serverId) {
    return repository.findById(serverId).orElse(null);
  }

  public boolean updateOne(Server oldServer, Server updatedServer) {
    if (updatedServer.getId() != oldServer.getId()
        || updatedServer.getTargetId() != oldServer.getTargetId()
        || updatedServer.isValidated() != oldServer.isValidated())
      return false;

    repository.save(updatedServer);
    return true;
  }

  public boolean deleteOne(Integer serverId) {
    Server server = repository.findById(serverId).orElse(null);
    if (server == null) return false;

    attacksProxy.deleteAttacksByServer(serverId);

    try {
      targetsProxy.decreaseServers(server.getTargetId());
    } catch (FeignException.FeignClientException ignored){}

    repository.deleteById(serverId);
    return true;
  }

  public boolean validateOne(Server server) {
    if (server.isValidated()) return false;
    server.setValidated(true);
    repository.save(server);
    return true;
  }

  public Iterable<Server> getAllByTargetId(Integer targetId) {
    return repository.findAllByTargetId(targetId);
  }

  public void deleteAllByTargetId(Integer targetId) {
    List<Server> servers = (List<Server>) repository.findAllByTargetId(targetId);
    repository.deleteAllByTargetId(targetId);

    for (Server server : servers) {
      attacksProxy.deleteAttacksByServer(server.getId());
    }
  }

}
