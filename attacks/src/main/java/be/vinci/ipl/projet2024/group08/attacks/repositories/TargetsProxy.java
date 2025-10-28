package be.vinci.ipl.projet2024.group08.attacks.repositories;

import be.vinci.ipl.projet2024.group08.attacks.models.Target;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Repository
@FeignClient (name = "targets")
public interface TargetsProxy {

    @GetMapping ("/targets/{targetId}")
    ResponseEntity<Target> getOneTargetById(@PathVariable int targetId);
}

