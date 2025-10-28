package be.vinci.ipl.projet2024.group08.Models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Target {

    private int id;

    private String companyName;

    private String domain;

    private String location;

    private Integer employees;

    private Integer servers;

    private Double revenue;
}