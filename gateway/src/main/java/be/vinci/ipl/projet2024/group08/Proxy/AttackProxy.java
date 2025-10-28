package be.vinci.ipl.projet2024.group08.Proxy;

import be.vinci.ipl.projet2024.group08.Models.Attack;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@Repository
@FeignClient(name = "attack")
public interface AttackProxy {

    @GetMapping("/attacks")
    Iterable<Attack> getAttacks();

    @PostMapping("/attacks")
    ResponseEntity<String> createAttack(@RequestBody int targetId);

    @GetMapping("/attacks/{idAttack}")
    Attack getAttack(@PathVariable int idAttack);

    @DeleteMapping("/attacks/{idAttack}")
    ResponseEntity<Void> deleteAttack(@PathVariable int idAttack);

    @PatchMapping("/attacks/{idAttack}/notes")
    ResponseEntity<Void> updateNotes(@PathVariable int idAttack, String notes);

    @PatchMapping("/attacks/{idAttack}/server")
    ResponseEntity<Void> addServer(@PathVariable int idAttack, int serverId);

    @PatchMapping("/attacks/{idAttack}/exploit")
    ResponseEntity<Void> addExploit(@PathVariable int idAttack, int exploitId);

    @PostMapping("/attacks/{idAttack}/launch")
    ResponseEntity<Void> launchAttack(@PathVariable int idAttack);

    @PostMapping("/attacks/{idAttack}/result")
    ResponseEntity<Void> addResult(@PathVariable int idAttack, String result);
}
