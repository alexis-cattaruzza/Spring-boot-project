package be.vinci.ipl.projet2024.group08.mockusers.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class User {
  private int id;
  private String name;
  private String email;
  private String role;
}
