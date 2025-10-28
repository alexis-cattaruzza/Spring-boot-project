package be.vinci.ipl.projet2024.group08.Models;

import java.util.regex.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserUnSafe {
    private static final String EMAIL_REGEX = "^.*@.*$";

    private String name;
    private String email;
    private String password;

    public boolean isValid() {
        return name != null
                && !name.isEmpty()
                && !name.isBlank()
                && email != null
                && !email.isEmpty()
                && !email.isBlank()
                && Pattern.matches(EMAIL_REGEX, email)
                && password != null
                && !password.isEmpty()
                && !password.isBlank();
    }

    public User toUser() {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        return user;
    }

    public Credentials toCrdentials() {
        return new Credentials(email, password);

    }
}