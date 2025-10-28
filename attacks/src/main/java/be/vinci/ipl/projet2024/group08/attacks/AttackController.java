package be.vinci.ipl.projet2024.group08.attacks;

import be.vinci.ipl.projet2024.group08.attacks.models.Attack;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AttackController {

    private final AttacksService attacksService;

    public AttackController(AttacksService attacksService){
        this.attacksService = attacksService;
    }

    @GetMapping ("/attacks")
    public Iterable<Attack> getAllAttacks(){
        return attacksService.getAll();
    }

    @PostMapping ("/attacks")
    public ResponseEntity<String> createAttack(@RequestBody int targetId){
        Attack newAttack = attacksService.create(targetId);
        if(newAttack != null){
            return new ResponseEntity<>(newAttack.toString(), HttpStatus.CREATED);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @GetMapping ("/attacks/{idAttack}")
    public ResponseEntity<Attack> getAttack(@PathVariable int idAttack){
        Attack attack = attacksService.getOneById(idAttack);
        if(attack != null){
            return new ResponseEntity<>(attack, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping ("/attacks/{idAttack}")
    public ResponseEntity<Void> deleteAttack(@PathVariable int idAttack){
        if(attacksService.getOneById(idAttack) != null){
            attacksService.deleteOneById(idAttack);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PatchMapping ("/attacks/{idAttack}/notes")
    public ResponseEntity<Void> updateNotes(@PathVariable int idAttack, @RequestBody String notes){
        if(attacksService.getOneById(idAttack) != null){
            attacksService.updateNotes(idAttack, notes);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PatchMapping ("/attacks/{idAttack}/server")
    public ResponseEntity<Void> addServer(@PathVariable int idAttack, @RequestBody int serverId){
        if(attacksService.getOneById(idAttack) != null){
            if(attacksService.addServer(idAttack, serverId)){
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PatchMapping ("/attacks/{idAttack}/exploit")
    public ResponseEntity<Void> addExploit(@PathVariable int idAttack, @RequestBody int exploitId){
        if(attacksService.getOneById(idAttack) != null){
            if(attacksService.addExploit(idAttack, exploitId)){
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping ("/attacks/{idAttack}/launch")
    public ResponseEntity<Void> launchAttack(@PathVariable int idAttack){
        if(attacksService.getOneById(idAttack) != null){
            if(attacksService.launchAttack(idAttack)){
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping ("/attacks/{idAttack}/result")
    public ResponseEntity<Void> addResult(@PathVariable int idAttack, @RequestBody String result){
        if(attacksService.getOneById(idAttack) != null){
            if(attacksService.registerResult(idAttack, result)){
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping ("/attacks/target/{targetId}")
    public ResponseEntity<Void> deleteAttacksByTarget(@PathVariable int targetId){
        attacksService.deleteAttacksByTargetId(targetId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping ("/attacks/server/{serverId}")
    public ResponseEntity<Void> deleteAttacksByServer(@PathVariable int serverId){
        attacksService.deleteAttacksByServerId(serverId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping ("/attacks/exploit/{exploitId}")
    public ResponseEntity<Void> deleteAttacksByExploit(@PathVariable int exploitId){
        attacksService.deleteAttacksByExploitId(exploitId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
