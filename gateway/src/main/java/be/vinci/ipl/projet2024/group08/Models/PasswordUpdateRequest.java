package be.vinci.ipl.projet2024.group08.Models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class PasswordUpdateRequest {
    private Credentials credentials;
    private String newPassword;
}