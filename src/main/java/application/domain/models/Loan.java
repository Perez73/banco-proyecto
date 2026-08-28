package application.domain.models;

import application.domain.valueObjects.LoanStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class Loan {
    private Long id;
    private String loanType; // Consumo, Vehículo, Hipotecario, Empresarial
    private String applicantIdentification;
    private BigDecimal requestedAmount;
    private BigDecimal approvedAmount;
    private BigDecimal interestRate;
    private Integer termInMonths;
    private LoanStatus status;
    private LocalDate approvalDate;
    private LocalDate disbursementDate;
    private String destinationAccountNumber;
}