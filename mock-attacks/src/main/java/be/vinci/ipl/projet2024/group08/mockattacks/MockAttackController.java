package be.vinci.ipl.projet2024.group08.mockattacks;

import be.vinci.ipl.projet2024.group08.mockattacks.models.MockAttack;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class MockAttackController {

    @GetMapping ("/attacks")
    public Iterable<MockAttack> getAttacks(){
        List<MockAttack> attacks = new ArrayList<>();
        attacks.add(new MockAttack(1, 1, 1, 1, MockAttack.Statut.PLANIFIEE, "notes"));
        attacks.add(new MockAttack(2, 2, 2, 2, MockAttack.Statut.EN_COURS, "notes"));
        attacks.add(new MockAttack(3, 3, 3, 3, MockAttack.Statut.TERMINEE, "notes"));
        attacks.add(new MockAttack(4, 4, 4, 4, MockAttack.Statut.ECHOUEE, "notes"));
        return attacks;
    }

    @PostMapping ("/attacks")
    public ResponseEntity<String> createAttack(@RequestBody int targetId){
        MockAttack newAttack = new MockAttack(targetId);
        return new ResponseEntity<>("Attack id:" + newAttack.getId() + "\n Target id:" + newAttack.getTargetId(),
                                    HttpStatus.CREATED);
    }

    @GetMapping ("/attacks/{idAttack}")
    public MockAttack getAttack(@PathVariable int idAttack){
        return new MockAttack(idAttack, 1, 1, 1, MockAttack.Statut.PLANIFIEE, "notes");
    }

    @DeleteMapping ("/attacks/{idAttack}")
    public ResponseEntity<Void> deleteAttack(@PathVariable int idAttack){
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PatchMapping ("/attacks/{idAttack}/notes")
    public ResponseEntity<Void> updateNotes(@PathVariable int idAttack, String notes){
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PatchMapping ("/attacks/{idAttack}/server")
    public ResponseEntity<Void> addServer(@PathVariable int idAttack, int serverId){
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PatchMapping ("/attacks/{idAttack}/exploit")
    public ResponseEntity<Void> addExploit(@PathVariable int idAttack, int exploitId){
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping ("/attacks/{idAttack}/launch")
    public ResponseEntity<Void> launchAttack(@PathVariable int idAttack){
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping ("/attacks/{idAttack}/result")
    public ResponseEntity<Void> addResult(@PathVariable int idAttack, String result){
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping ("/attacks/target/{targetId}")
    public ResponseEntity<Void> deleteAttacksByTarget(@PathVariable int targetId){
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping ("/attacks/server/{serverId}")
    public ResponseEntity<Void> deleteAttacksByServer(@PathVariable int serverId){
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping ("/attacks/exploit/{exploitId}")
    public ResponseEntity<Void> deleteAttacksByExploit(@PathVariable int exploitId){
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
