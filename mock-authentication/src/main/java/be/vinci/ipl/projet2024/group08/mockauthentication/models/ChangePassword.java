package be.vinci.ipl.projet2024.group08.mockauthentication.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ChangePassword {
  private String email;
  private String oldPassword;
  private String newPassword;

  public boolean invalid() {
    return email == null || email.isBlank() ||
        oldPassword == null || oldPassword.isBlank() ||
        newPassword == null || newPassword.isBlank();
  }
}
