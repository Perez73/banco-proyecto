package application.services;

import application.domain.models.BankAccount;
import application.domain.models.Loan;
import application.domain.valueObjects.LoanStatus;
import application.infrastructure.repositories.BankAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class LoanService {

    private final BankAccountRepository accountRepository;
    private final BitacoraService bitacoraService;

    public LoanService(BankAccountRepository accountRepository, BitacoraService bitacoraService) {
        this.accountRepository = accountRepository;
        this.bitacoraService = bitacoraService;
    }

    @Transactional
    public void desembolsarPrestamo(Loan loan, Long idAnalista) {
        // Regla: Solo préstamos aprobados se pueden desembolsar
        if (!LoanStatus.APPROVED.equals(loan.getStatus())) {
            throw new IllegalStateException("El préstamo debe estar en estado APROBADO para ser desembolsado.");
        }

        // Regla: Validar cuenta de destino activa
        BankAccount cuenta = accountRepository.findByAccountNumber(loan.getDestinationAccountNumber())
                .orElseThrow(() -> new IllegalArgumentException("La cuenta destino no existe."));

        if (!cuenta.isActive()) {
            throw new IllegalStateException("La cuenta destino no se encuentra activa.");
        }

        // Regla: Impacto Financiero
        cuenta.setCurrentBalance(cuenta.getCurrentBalance().add(loan.getApprovedAmount()));
        accountRepository.save(cuenta);

        loan.setStatus(LoanStatus.DISBURSED);
        loan.setDisbursementDate(LocalDate.now());

        // Registro de Auditoría NoSQL
        Map<String, Object> detalles = new HashMap<>();
        detalles.put("montoAprobado", loan.getApprovedAmount());
        detalles.put("tasaInteres", loan.getInterestRate());
        detalles.put("cuentaDestino", loan.getDestinationAccountNumber());

        bitacoraService.registrarOperacion("Desembolso_Prestamo", idAnalista, 
                "ANALISTA_INTERNO_BANCO", loan.getId().toString(), detalles);
    }
}