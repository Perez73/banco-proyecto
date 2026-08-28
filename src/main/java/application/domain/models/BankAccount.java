package application.domain.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "bank_accounts")
public class BankAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accountNumber;
    private String holderName;
    private String holderIdentification;
    private BigDecimal currentBalance;
    private boolean active;

    // Constructor vacío (obligatorio para JPA)
    public BankAccount() {
    }

    // Constructor completo
    public BankAccount(String accountNumber, String holderName, String holderIdentification, BigDecimal currentBalance, boolean active) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.holderIdentification = holderIdentification;
        this.currentBalance = currentBalance;
        this.active = active;
    }

    // --- LÓGICA DE NEGOCIO ---

    public boolean hasSufficientBalance(BigDecimal amount) {
        if (amount == null || this.currentBalance == null) {
            return false;
        }
        return this.currentBalance.compareTo(amount) >= 0;
    }

    // --- GETTERS Y SETTERS ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public String getHolderIdentification() {
        return holderIdentification;
    }

    public void setHolderIdentification(String holderIdentification) {
        this.holderIdentification = holderIdentification;
    }

    public BigDecimal getCurrentBalance() {
        return currentBalance;
    }

    public void setCurrentBalance(BigDecimal currentBalance) {
        this.currentBalance = currentBalance;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
