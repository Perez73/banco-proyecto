package application.domain.models;

import application.domain.valueObjects.UserStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Customer extends Person {
    private UserStatus status;
    private final String role = "Cliente Persona Natural";

    public boolean isAdult() {
        if (getBirthDate() == null) return false;
        return getBirthDate().isBefore(java.time.LocalDate.now().minusYears(18));
    }
}