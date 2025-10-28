package be.vinci.ipl.projet2024.group08.attacks;

import be.vinci.ipl.projet2024.group08.attacks.models.Attack;
import be.vinci.ipl.projet2024.group08.attacks.models.Exploit;
import be.vinci.ipl.projet2024.group08.attacks.models.Server;
import be.vinci.ipl.projet2024.group08.attacks.repositories.AttacksRepository;
import be.vinci.ipl.projet2024.group08.attacks.repositories.ExploitsProxy;
import be.vinci.ipl.projet2024.group08.attacks.repositories.ServersProxy;
import be.vinci.ipl.projet2024.group08.attacks.repositories.TargetsProxy;
import feign.FeignException;
import org.springframework.stereotype.Service;

/**
 Service class for managing attacks.
 */
@Service
public class AttacksService {

    private final AttacksRepository attacksRepository;
    private final TargetsProxy targetsProxy;
    private final ExploitsProxy exploitsProxy;
    private final ServersProxy serversProxy;

    /**
     Constructor for AttacksService.

     @param attacksRepository the repository for managing attacks
     @param targetsProxy      the proxy for accessing target services
     @param exploitsProxy     the proxy for accessing exploit services
     @param serversProxy      the proxy for accessing server services
     */
    public AttacksService(AttacksRepository attacksRepository, TargetsProxy targetsProxy, ExploitsProxy exploitsProxy,
                          ServersProxy serversProxy){
        this.attacksRepository = attacksRepository;
        this.targetsProxy = targetsProxy;
        this.exploitsProxy = exploitsProxy;
        this.serversProxy = serversProxy;
    }

    /**
     Retrieves all attacks.

     @return an iterable collection of all attacks
     */
    public Iterable<Attack> getAll(){
        return attacksRepository.findAll();
    }

    /**
     Creates a new attack with the given target ID.

     @param targetId the ID of the target

     @return the created attack, or null if the target does not exist
     */
    public Attack create(int targetId){
        try{
            targetsProxy.getOneTargetById(targetId);
        } catch(FeignException.FeignClientException ignored) {
            return null;
        }
        Attack newAttack = new Attack();
        newAttack.setTargetId(targetId);
        return attacksRepository.save(newAttack);
    }

    /**
     Retrieves an attack by its ID.

     @param id the ID of the attack

     @return the attack, or null if not found
     */
    public Attack getOneById(int id){
        return attacksRepository.findById(id).orElse(null);
    }

    /**
     Deletes an attack by its ID.

     @param id the ID of the attack to delete
     */
    public void deleteOneById(int id){
        attacksRepository.deleteById(id);
    }

    /**
     Updates the notes of an attack.

     @param id    the ID of the attack
     @param notes the new notes
     */
    public void updateNotes(int id, String notes){
        Attack attack = attacksRepository.findById(id).orElse(null);
        if(attack != null){
            attack.setNotes(notes);
            attacksRepository.save(attack);
        }
    }

    /**
     Adds a server to an attack.

     @param id       the ID of the attack
     @param serverId the ID of the server

     @return true if the server was added, false otherwise
     */
    public boolean addServer(int id, int serverId){
        try{
            Server server = serversProxy.getOneServerById(serverId).getBody();
            // Check if the server exists and is validated
            if(server == null || !server.isValidated()){
                return false;
            }
        } catch(FeignException.FeignClientException ignored) {
        }
        Attack attack = attacksRepository.findById(id).orElse(null);
        if(attack != null){
            attack.setServerId(serverId);
            attacksRepository.save(attack);
            return true;
        }
        return false;
    }

    /**
     Adds an exploit to an attack.

     @param id        the ID of the attack
     @param exploitId the ID of the exploit

     @return true if the exploit was added, false otherwise
     */
    public boolean addExploit(int id, int exploitId){
        try{
            Exploit exploit = exploitsProxy.getOneExploitById(exploitId).getBody();
            // Check if the exploit exists and is validated
            if(exploit == null || !exploit.isValidated()){
                return false;
            }
        } catch(FeignException.FeignClientException ignored) {
        }
        Attack attack = attacksRepository.findById(id).orElse(null);
        if(attack != null){
            attack.setExploitId(exploitId);
            attacksRepository.save(attack);
            return true;
        }
        return false;
    }

    /**
     Launches an attack.

     @param id the ID of the attack

     @return true if the attack was launched, false if : the attack does not exist, the attack has no server or exploit, or the attack is already launched
     */
    public boolean launchAttack(int id){
        Attack attack = attacksRepository.findById(id).orElse(null);
        if(attack != null){
            // Check if the attack has a server and an exploit, and is not already launched
            if(attack.getExploitId() != 0 || attack.getServerId() != 0 || attack.getStatus().equals(
                    Attack.Status.PLANIFIEE)){
                attack.setStatus(Attack.Status.EN_COURS);
                attacksRepository.save(attack);
                return true;
            }
        }
        return false;
    }

    /**
     Registers the result of an attack.

     @param id     the ID of the attack
     @param result the result of the attack ("terminée" or "échouée")

     @return true if the result is registered, false if : the attack does not exist, the attack is not launched, or the result is invalid
     */
    public boolean registerResult(int id, String result){
        Attack attack = attacksRepository.findById(id).orElse(null);
        if(attack != null){
            // Check if the attack is launched and if the result is valid
            if(attack.getStatus().equals(Attack.Status.EN_COURS) || result.equals("terminée") || result.equals(
                    "échouée")){
                attack.setStatus(Attack.Status.fromValue(result));
                attacksRepository.save(attack);
                return true;
            }
        }
        return false;
    }

    /**
     Deletes all attacks associated with a specific target ID.

     @param targetId the ID of the target
     */
    public void deleteAttacksByTargetId(int targetId){
        Iterable<Attack> attacks = attacksRepository.findAllByTargetId(targetId);
        for(Attack attack : attacks){
            deleteOneById(attack.getId());
        }
    }

    /**
     Deletes all attacks associated with a specific server ID.

     @param serverId the ID of the server
     */
    public void deleteAttacksByServerId(int serverId){
        Iterable<Attack> attacks = attacksRepository.findAllByServerId(serverId);
        for(Attack attack : attacks){
            deleteOneById(attack.getId());
        }
    }

    /**
     Deletes all attacks associated with a specific exploit ID.

     @param exploitId the ID of the exploit
     */
    public void deleteAttacksByExploitId(int exploitId){
        Iterable<Attack> attacks = attacksRepository.findAllByExploitId(exploitId);
        for(Attack attack : attacks){
            deleteOneById(attack.getId());
        }
    }

}
