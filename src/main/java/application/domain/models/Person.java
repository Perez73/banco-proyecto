package application.domain.models;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public abstract class Person {
    private String indentification;
    private String fullName;
    private String email;
    private String phone;
    private LocalDate birthDate;
    private String address;
}