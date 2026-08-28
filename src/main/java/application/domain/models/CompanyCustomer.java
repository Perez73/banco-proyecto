package application.domain.models;


import application.domain.valueObjects.UserStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CompanyCustomer {
    private String companyName; // Razón Social
    private String nit;          // Número de identificación Fiscal
    private String email;
    private String phone;
    private String address;
    private Person legalRepresentative; // Referencia a Persona Natural
    private UserStatus status;
    private final String role = "Cliente Empresa";
}