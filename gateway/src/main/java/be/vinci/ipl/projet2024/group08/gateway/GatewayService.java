package be.vinci.ipl.projet2024.group08.gateway;

import be.vinci.ipl.projet2024.group08.Models.*;
import be.vinci.ipl.projet2024.group08.Proxy.*;
import be.vinci.ipl.projet2024.group08.exception.ConflictException;
import be.vinci.ipl.projet2024.group08.exception.UnauthorizedException;
import feign.FeignException;
import jakarta.ws.rs.NotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class GatewayService {

    private final AuthenticationProxy authenticationProxy;
    private final UserProxy userProxy;
    private final ExploitProxy exploitProxy;
    private final TargetProxy targetProxy;
    private final ServerProxy serverProxy;
    private final AttackProxy attackProxy;




    public GatewayService(AuthenticationProxy authenticationProxy,
                          UserProxy userProxy,
                          ExploitProxy exploitProxy,
                          TargetProxy targetProxy,
                          ServerProxy serverProxy,
                          AttackProxy attackProxy) {
        this.authenticationProxy = authenticationProxy;
        this.userProxy = userProxy;
        this.exploitProxy = exploitProxy;
        this.targetProxy = targetProxy;
        this.serverProxy = serverProxy;
        this.attackProxy = attackProxy;
    }

    /**
     * Retrieves a user by email.
     *
     * @param email The email of the user.
     * @return The retrieved user.
     * @throws NotFoundException If the user is not found.
     */
    public ResponseEntity<User> getUserByMail(String email) throws NotFoundException {
        try {
            return userProxy.getOneUserByEmail(email);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Create a user.
     *
     * @param user The user.
     * @return The user created.
     * @throws ConflictException If a user already exist with this email.
     */
    public ResponseEntity<User> createUser(UserUnSafe user) throws ConflictException {
        try {
            return userProxy.createUser(user);
        } catch (FeignException e) {
            if (e.status() == 409) throw new ConflictException();
            else throw e;
        }
    }

    /**
     * Delete a user by id.
     *
     * @param id The id of the user.
     * @throws NotFoundException If the user is not found.
     */
    public void deleteUser(int id) throws NotFoundException {
        try {
            userProxy.deleteUser(id);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Retrieves a user by id.
     *
     * @param id The id of the user.
     * @return The retrieved user.
     * @throws NotFoundException If the user is not found.
     */
    public ResponseEntity<User> getUser(int id) throws NotFoundException {
        try {
            return userProxy.getOneUserById(id);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Verifies the validity of a token.
     *
     * @param token The authentication token to be verified.
     * @return The username associated with the token.
     * @throws UnauthorizedException If the token is not valid.
     */
    public ResponseEntity<String> verify(@RequestBody String token) throws UnauthorizedException {
        try {
            return authenticationProxy.verify(token);
        } catch (FeignException e) {
            if (e.status() == 401) throw new UnauthorizedException();
            else throw e;
        }
    }

    /**
     * Patch the name of a user by is.
     *
     * @param id The id of the user.
     * @param name The name to patch.
     * @throws NotFoundException If the user is not found.
     */
    public void patchName(int id, String name) {
        try {
            userProxy.patchUserName(id, name);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Patch the role of a user by id.
     *
     * @param id The id of the user.
     * @param role The role to patch.
     * @throws NotFoundException If the user is not found.
     */
    public void patchRole(int id, String role) {
        try {
            userProxy.patchUserRole(id, role);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Patch the password of a user by id.
     *
     * @param id The id of the user.
     * @throws NotFoundException If the user is not found.
     */
    public void patchPassword(int id) {
        try {
            userProxy.patchPassword(id);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Login the user by email and password.
     *
     * @param credentials The credentials of the user.
     * @return The retrieved user.
     * @throws NotFoundException If the user is not found.
     */
    public String loginUser(Credentials credentials) {
        try {
            return userProxy.loginUser(credentials);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Retrieves all exploits by the id of the user.
     *
     * @return The retrieved exploits.
     */
    public ArrayList<Exploit> getExploitsByUser(int id) {
        return userProxy.getExploits(id);
    }

    /**
     * Retrieves all targets.
     *
     * @return The retrieved targets.
     */
    public ResponseEntity<List<Target>> getTargets(int minServers, double minRevenue) {
        return targetProxy.getAllTargets(minServers, minRevenue);
    }

    /**
     * Create a target.
     *
     * @param target The target.
     * @return The created target.
     */
    public ResponseEntity<Void> createTarget(Target target) {
        return targetProxy.createTarget(target);
    }

    /**
     * Receive a target by id.
     *
     * @param targetId The id of the target.
     * @return The target founded.
     * @throws NotFoundException If the target is not found.
     */
    public ResponseEntity<Target> getTarget(int targetId) {
        try {
            return targetProxy.getTargetById(targetId);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Modify a target.
     *
     * @param targetId The id of the target.
     * @param target The new target data.
     * @throws NotFoundException If the target is not found.
     */
    public void putTarget(int targetId, Target target) {
        try {
            targetProxy.updateTarget(targetId, target);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Delete a target by id.
     *
     * @param targetId The id of the target.
     * @throws NotFoundException If the target is not found.
     */
    public void deleteTarget(int targetId) {
        try {
            targetProxy.deleteTarget(targetId);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Receive all the servers of a target by id.
     *
     * @param targetId The id of the target.
     * @return All the servers of the target.
     */
    public ResponseEntity<List<Server>> getServers(int targetId) {
        return serverProxy.getServersByTarget(targetId);
    }

    /**
     * Receive all the colocated targets.
     *
     * @return All the colocated targets.
     */
    public ResponseEntity<List<Map<String, Object>>> getColocated() {
        return targetProxy.getColocatedTargets();
    }

    /**
     * Create a server.
     *
     * @param server The server.
     * @return The created server.
     */
    public ResponseEntity<Server> createServer(Server server) {
        return serverProxy.createOne(server);
    }

    /**
     * Receive a server by id.
     *
     * @param serverId The id of the server.
     * @return The received server.
     * @throws NotFoundException If the server is not found.
     */
    public ResponseEntity<Server> getServer(int serverId) {
        try {
            return serverProxy.getOne(serverId);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Modify the server by id.
     *
     * @param serverId      The id of the server.
     * @param updatedServer The new data.
     * @throws NotFoundException If the server is not found.
     */
    public void putServer(int serverId, Server updatedServer) {
        try {
            serverProxy.updateOne(serverId, updatedServer);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Delete a server by id.
     *
     * @param serverId The id of the server.
     */
    public void deleteServer(int serverId) {
        serverProxy.deleteOne(serverId);
    }

    /**
     * Validate a server by id.
     *
     * @param serverId The id of the server.
     */
    public void validateServer(int serverId) {
        serverProxy.validateOne(serverId);
    }

    /**
     * Gets all exploits by server type.
     *
     * @param serverType The type of the server.
     * @return All the exploits.
     */
    public Iterable<Exploit> getExploits(String serverType) {
        return exploitProxy.getAllExploits(serverType);
    }

    /**
     * Receive an exploit by id.
     *
     * @param exploitId The id of the exploit.
     * @return The received exploit.
     */
    public ResponseEntity<Exploit> getExploit(int exploitId) {
        return exploitProxy.getOneExploitById(exploitId);
    }

    /**
     * Create an exploit.
     *
     * @param exploit The data's of the exploit to create.
     * @return The data of the created exploit.
     */
    public ResponseEntity<Exploit> createExploit(Exploit exploit) {
        return exploitProxy.createExploit(exploit);
    }

    /**
     * Modify an exploit by id.
     *
     * @param exploitId The id of the exploit.
     * @throws NotFoundException if the exploit is not found.
     */
    public void putExploit(int exploitId, Exploit exploit) {
        try {
            exploitProxy.modifyOneExploitById(exploitId, exploit);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Delete an exploit by id.
     *
     * @param exploitId The id of the exploit.
     * @return The deleted exploit.
     * @throws NotFoundException if the exploit is not found.
     */
    public ResponseEntity<Void> deleteExploit(int exploitId) {
        try {
            return exploitProxy.deleteOneExploitById(exploitId);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Validate an exploit by id.
     *
     * @param exploitId The id of the server.
     */
    public void validateExploit(int exploitId) {
        exploitProxy.validateOneExploitById(exploitId);
    }

    /**
     * Receive all the attacks.
     *
     * @return The received attacks.
     */
    public Iterable<Attack> getAttacks() {
        return attackProxy.getAttacks();
    }

    /**
     * Create an attack by target.
     *
     * @param targetId The id of the target.
     */
    public void createAttack(int targetId) {
        attackProxy.createAttack(targetId);
    }

    /**
     * Receive an attack by id.
     *
     * @param attackId The id of the attack.
     * @return The received attack.
     * @throws NotFoundException if the attack is not found.
     */
    public Attack getAttack(int attackId) {
        try {
            return attackProxy.getAttack(attackId);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Delete an attack by id.
     *
     * @param attackId The id of the attack.
     * @throws NotFoundException if the attack is not found.
     */
    public void deleteAttack(int attackId) {
        try {
            attackProxy.deleteAttack(attackId);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Modify the note of the attack by id.
     *
     * @param attackId The id of the attack.
     * @param note The new notes.
     * @throws NotFoundException if the attack is not found.
     */
    public void patchNotes(int attackId, String note) {
        try {
            attackProxy.updateNotes(attackId, note);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Modify the server of the attack by id.
     *
     * @param attackId The id of the attack.
     * @param serverId The id of the note.
     * @throws NotFoundException if the attack is not found.
     */
    public void addServer(int attackId, int serverId) {
        try {
            attackProxy.addServer(attackId, serverId);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Modify the exploit of the attack by id.
     *
     * @param attackId The id of the attack.
     * @param exploitId The id of the exploit.
     * @throws NotFoundException if the attack is not found.
     */
    public void patchAttackExploit(int attackId, int exploitId) {
        try {
            attackProxy.addExploit(attackId, exploitId);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }

    }

    /**
     * Launch an attack by id.
     *
     * @param attackId The id of the attack.
     * @throws NotFoundException if the attack is not found.
     */
    public void createLaunch(int attackId) {
        try {
            attackProxy.launchAttack(attackId);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }

    /**
     * Create the result of the attack by id.
     *
     * @param attackId The id of the attack.
     * @param result The result de write.
     * @throws NotFoundException if the attack is not found.
     */
    public void createResult(int attackId, String result) {
        try {
            attackProxy.addResult(attackId , result);
        } catch (FeignException e) {
            if (e.status() == 404) throw new NotFoundException();
            else throw e;
        }
    }
}