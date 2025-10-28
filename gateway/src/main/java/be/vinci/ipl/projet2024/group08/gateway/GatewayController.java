package be.vinci.ipl.projet2024.group08.gateway;

import be.vinci.ipl.projet2024.group08.Models.*;
import be.vinci.ipl.projet2024.group08.exception.ConflictException;
import be.vinci.ipl.projet2024.group08.exception.UnauthorizedException;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class GatewayController {

    private final GatewayService service;

    public GatewayController(GatewayService service) {
        this.service = service;
    }

    @GetMapping("/users")
    public ResponseEntity<User> getUser(@RequestBody String email, @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            ResponseEntity<User> user = service.getUserByMail(email);
            return new ResponseEntity<>(user.getBody(), HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/users")
    public ResponseEntity<User> createUser(@RequestBody UserUnSafe user) {

        if (user.getPassword() == null || user.getPassword().isBlank() || user.getEmail() == null
                || user.getEmail().isBlank() || user.getName() == null || user.getName().isBlank())
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        try {
            ResponseEntity<User> u = service.createUser(user);
            return new ResponseEntity<>(u.getBody(), HttpStatus.CREATED);
        } catch (ConflictException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> connect(@RequestBody Credentials credentials) {

        if (credentials.getPassword() == null || credentials.getPassword().isBlank()
                || credentials.getEmail() == null || credentials.getEmail().isBlank()) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        try {
            String token = service.loginUser(credentials);
            return new ResponseEntity<>(token, HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<User> getOne(@PathVariable int userId, @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            ResponseEntity<User> user = service.getUser(userId);
            return new ResponseEntity<>(user.getBody(), HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<Void> deleteOne(@PathVariable int userId, @RequestHeader("Authorization") String token) {

        try {
            verifyAdminOrCurrentUser(token, userId);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.deleteUser(userId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/users/{userId}/name")
    public ResponseEntity<Void> patchName(@PathVariable int userId, @RequestBody String name, @RequestHeader("Authorization") String token)  {

        try {
            verifyAdminOrCurrentUser(token, userId);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.patchName(userId, name);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/users/{userId}/role")
    public ResponseEntity<Void> patchRole(@PathVariable int userId, @RequestBody String role, @RequestHeader("Authorization") String token)  {

        try {
            verifyAdmin(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.patchRole(userId, role);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/users/{userId}/password")
    public ResponseEntity<Void> patchPassword(@PathVariable int userId,
                                              @RequestHeader("Authorization") String token)  {
        try {
            verifyAdminOrCurrentUser(token, userId);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.patchPassword(userId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/users/{userId}/exploits")
    public ResponseEntity<ArrayList<Exploit>> getExploits(@PathVariable int userId,
                                                          @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        ArrayList<Exploit> exploits = service.getExploitsByUser(userId);
        return new ResponseEntity<>(exploits, HttpStatus.OK);

    }

    @GetMapping("/target")
    public ResponseEntity<List<Target>> getTargets(@RequestParam(required = false) Integer minServers, @RequestParam(required = false) Double minRevenue,
                                                   @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        ResponseEntity<List<Target>> exploits = service.getTargets(minServers, minRevenue);
        return new ResponseEntity<>(exploits.getBody(), HttpStatus.OK);

    }

    @PostMapping("/target")
    public ResponseEntity<Void> createTarget(@RequestBody Target target, @RequestHeader("Authorization") String token)  {
        if (target.getCompanyName() == null || target.getCompanyName().isBlank() || target.getDomain() == null
                || target.getDomain().isBlank() || target.getLocation() == null || target.getLocation().isBlank()
                || target.getEmployees() == null || target.getRevenue() == null)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        try {
            verifyAdmin(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        ResponseEntity<Void> t = service.createTarget(target);
        return new ResponseEntity<>(t.getBody(), HttpStatus.CREATED);
    }

    @GetMapping("/targets/{targetId}")
    public ResponseEntity<Target> getOneTarget(@PathVariable int targetId, @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            ResponseEntity<Target> target = service.getTarget(targetId);
            return new ResponseEntity<>(target.getBody(), HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/targets/{targetId}")
    public ResponseEntity<Void> putTarget(@PathVariable int targetId, @RequestBody Target updatedTarget, @RequestHeader("Authorization") String token)  {

        try {
            verifyAdmin(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.putTarget(targetId, updatedTarget);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    @DeleteMapping("/targets/{targetId}")
    public ResponseEntity<Void> deleteTarget(@PathVariable int targetId, @RequestHeader("Authorization") String token)  {

        try {
            verifyAdmin(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.deleteTarget(targetId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/targets/{targetId}/servers")
    public ResponseEntity<List<Server>> getServers(@PathVariable int targetId, @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        ResponseEntity<List<Server>> servers = service.getServers(targetId);
        return new ResponseEntity<>(servers.getBody(), HttpStatus.OK);
    }

    @GetMapping("/targets/colocated")
    public ResponseEntity<List<Map<String, Object>>> getColocated(@RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        ResponseEntity<List<Map<String, Object>>> targets = service.getColocated();
        return new ResponseEntity<>(targets.getBody(), HttpStatus.OK);
    }

    @PostMapping("/servers")
    public ResponseEntity<Server> createServer(@RequestBody Server server, @RequestHeader("Authorization") String token)  {
        if (server.getIpAddress() == null || server.getIpAddress().isBlank() || server.getTargetId() <= 0
                || server.getServerType() == null || server.getTechnology() == null || server.getTechnology().isBlank())
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        ResponseEntity<Server> respServer = service.createServer(server);
        return new ResponseEntity<>(respServer.getBody(), HttpStatus.CREATED);
    }

    @GetMapping("/servers/{serverId}")
    public ResponseEntity<Server> getServer(@PathVariable int serverId, @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            ResponseEntity<Server> server = service.getServer(serverId);
            return new ResponseEntity<>(server.getBody(), HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/servers/{serverId}")
    public ResponseEntity<Void> putServer(@PathVariable int serverId, @RequestBody Server updatedServer, @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.putServer(serverId, updatedServer);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/servers/{serverId}")
    public ResponseEntity<Void> deleteServer(@PathVariable int serverId, @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.deleteServer(serverId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/servers/{serverId}/validate")
    public ResponseEntity<Void> validateServer(@PathVariable int serverId, @RequestHeader("Authorization") String token)  {

        try {
            verifyAdmin(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.validateServer(serverId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/exploits")
    public ResponseEntity<Iterable<Exploit>> getExploits(@RequestParam(value = "serverType", required = false) String serverType, @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        Iterable<Exploit> exploits = service.getExploits(serverType);
        return new ResponseEntity<>(exploits, HttpStatus.OK);

    }

    @PostMapping("/exploits")
    public ResponseEntity<Exploit> createExploits(@RequestBody Exploit exploit,
                                                @RequestHeader("Authorization") String token)  {
        if (exploit.getName() == null || exploit.getName().isBlank() || exploit.getDescription() == null ||
                exploit.getDescription().isBlank() || exploit.getAuthorId() <= 0 || exploit.getServerType() == null
                || exploit.getServerType().isBlank() || exploit.getGuide() == null || exploit.getGuide().isBlank())
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        ResponseEntity<Exploit> exploitResponseEntity = service.createExploit(exploit);
        return new ResponseEntity<>(exploitResponseEntity.getBody(), HttpStatus.CREATED);
    }

    @GetMapping("/exploits/{exploitId}")
    public ResponseEntity<Exploit> getExploit(@PathVariable int exploitId, @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            ResponseEntity<Exploit> exploit = service.getExploit(exploitId);
            return new ResponseEntity<>(exploit.getBody(), HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/exploits/{exploitId}")
    public ResponseEntity<Void> putExploit(@PathVariable int exploitId, @RequestBody Exploit exploit, @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.putExploit(exploitId, exploit);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/exploits/{exploitId}")
    public ResponseEntity<Void> deleteExploit(@PathVariable int exploitId, @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            ResponseEntity<Void> exploit = service.deleteExploit(exploitId);
            return new ResponseEntity<>(exploit.getBody(), HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/exploits/{exploitId}/validate")
    public ResponseEntity<Void> validateExploit(@PathVariable int exploitId, @RequestHeader("Authorization") String token)  {

        try {
            verifyAdmin(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.validateExploit(exploitId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/attacks")
    public ResponseEntity<Iterable<Attack>> getAttacks(@RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            Iterable<Attack> attacks = service.getAttacks();
            return new ResponseEntity<>(attacks, HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/attacks")
    public ResponseEntity<Void> createAttack(@RequestBody int targetId,
                                             @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        service.createAttack(targetId);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/attacks/{attackId}")
    public ResponseEntity<Attack> getAttack(@PathVariable int attackId, @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            Attack attack = service.getAttack(attackId);
            return new ResponseEntity<>(attack, HttpStatus.OK);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/attacks/{attackId}")
    public ResponseEntity<Void> deleteAttack(@PathVariable int attackId, @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.deleteAttack(attackId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/attacks/{attackId}/notes")
    public ResponseEntity<Void> patchAttackNotes(@PathVariable int attackId, @RequestBody String note,
                                                 @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.patchNotes(attackId, note);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/attacks/{attackId}/server")
    public ResponseEntity<Void> patchAttackServer(@PathVariable int attackId, @RequestBody int serverid,
                                                  @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.addServer(attackId, serverid);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PatchMapping("/attacks/{attackId}/exploit")
    public ResponseEntity<Void> patchAttackExploit(@PathVariable int attackId, @RequestBody int exploitId,
                                                   @RequestHeader("Authorization") String token)  {

        try {
            verifyUser(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.patchAttackExploit(attackId, exploitId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/attacks/{attackId}/launch")
    public ResponseEntity<Void> createLaunch(@PathVariable int attackId,
                                             @RequestHeader("Authorization") String token)  {

        try {
            verifyAdmin(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.createLaunch(attackId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/attacks/{attackId}/result")
    public ResponseEntity<Void> createResult(@PathVariable int attackId, @RequestBody String result,
                                             @RequestHeader("Authorization") String token)  {

        try {
            verifyAdmin(token);
        } catch (UnauthorizedException e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        } catch (ForbiddenException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        try {
            service.createResult(attackId, result);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (NotFoundException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    private void verifyUser(String token) throws UnauthorizedException {
        if (token == null) throw new UnauthorizedException();

        ResponseEntity<String> emailFromToken = service.verify(token);
        if (!service.getUserByMail(emailFromToken.getBody()).getStatusCode().equals(HttpStatus.OK)) throw new ForbiddenException();
    }

    private void verifyAdminOrCurrentUser(String token, int userId) throws UnauthorizedException {
        if (token == null) throw new UnauthorizedException();

        ResponseEntity<String> emailFromToken = service.verify(token);
        User userToken = service.getUserByMail(emailFromToken.getBody()).getBody();
        User user = service.getUser(userId).getBody();

        if (!user.getEmail().equals(userToken.getEmail()) || !userToken.getRole().equals(User.Role.ADMIN))
            throw new ForbiddenException();
    }

    private void verifyAdmin(String token) throws UnauthorizedException {
        if (token == null) throw new UnauthorizedException();

        ResponseEntity<String> emailFromToken = service.verify(token);
        User userToken = service.getUserByMail(emailFromToken.getBody()).getBody();

        if (!userToken.getRole().equals(User.Role.ADMIN)) throw new ForbiddenException();
    }
}
