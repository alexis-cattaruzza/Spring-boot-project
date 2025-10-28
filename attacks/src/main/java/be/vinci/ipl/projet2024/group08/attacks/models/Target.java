package be.vinci.ipl.projet2024.group08.attacks.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Target {

    private int id;
    private String companyName;
    private String domain;
    private String location;
    private Integer employees;
    private Integer servers;
    private Double revenue;
}
