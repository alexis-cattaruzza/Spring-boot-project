package be.vinci.ipl.projet2024.group08.Proxy;

import be.vinci.ipl.projet2024.group08.Models.Credentials;
import be.vinci.ipl.projet2024.group08.Models.Exploit;
import be.vinci.ipl.projet2024.group08.Models.User;
import be.vinci.ipl.projet2024.group08.Models.UserUnSafe;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@Repository
@FeignClient(name = "users")
public interface UserProxy {

    @GetMapping("/users")
    ResponseEntity<User> getOneUserByEmail(@RequestParam("email") String email);

    @PostMapping("/users")
    ResponseEntity<User> createUser(@RequestBody UserUnSafe user);

    @PostMapping("/login")
    String loginUser(@RequestBody Credentials credentials);

    @GetMapping("/users/{userId}")
    ResponseEntity<User> getOneUserById(@PathVariable int userId);

    @DeleteMapping("/users/{userId}")
    ResponseEntity<Void> deleteUser(@PathVariable int userId);

    @PatchMapping("/users/{userId}/name")
    ResponseEntity<Void> patchUserName(@PathVariable int userId, @RequestBody String name);

    @PatchMapping("/users/{userId}/role")
    ResponseEntity<Void> patchUserRole(@PathVariable int userId, @RequestBody String role);

    @PatchMapping("/users/{userId}/password")
    void patchPassword(int id);

    @GetMapping("/users/{userId}/exploits")
    ArrayList<Exploit> getExploits(int id);
}
