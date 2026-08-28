package application.controllers;

import application.domain.models.Loan;
import application.services.LoanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prestamos")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/desembolsar")
    public ResponseEntity<String> desembolsarPrestamo(
            @RequestBody Loan loan,
            @RequestParam Long idAnalista) {
        
        loanService.desembolsarPrestamo(loan, idAnalista);
        return ResponseEntity.ok("Préstamo desembolsado con éxito y registrado en la bitácora.");
    }
}