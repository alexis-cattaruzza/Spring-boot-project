package be.vinci.ipl.projet2024.group08.mockauthentication.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UnsafeCredentials {
    private String email;
    private String password;

    public boolean invalid() {
        return email == null || email.isBlank() ||
                password == null || password.isBlank();
    }
}
