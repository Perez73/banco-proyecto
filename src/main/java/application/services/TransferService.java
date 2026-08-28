package application.services;

import application.domain.models.BankAccount;
import application.domain.models.Transfer;
import application.domain.valueObjects.TransferStatus;
import application.infrastructure.repositories.BankAccountRepository;
import application.infrastructure.repositories.TransferRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class TransferService {

    private final TransferRepository transferRepository;
    private final BankAccountRepository accountRepository;
    private final BitacoraService bitacoraService;

    public TransferService(TransferRepository transferRepository, 
                           BankAccountRepository accountRepository, 
                           BitacoraService bitacoraService) {
        this.transferRepository = transferRepository;
        this.accountRepository = accountRepository;
        this.bitacoraService = bitacoraService;
    }

    @Transactional
    public Transfer crearTransferencia(String cuentaOrigenNum, String cuentaDestinoNum, 
                                       BigDecimal monto, Long idUsuario) {
        
        BankAccount origen = accountRepository.findByAccountNumber(cuentaOrigenNum)
                .orElseThrow(() -> new IllegalArgumentException("La cuenta de origen no existe."));
        
        BankAccount destino = accountRepository.findByAccountNumber(cuentaDestinoNum)
                .orElseThrow(() -> new IllegalArgumentException("La cuenta de destino no existe."));

        if (!origen.isActive() || !destino.isActive()) {
            throw new IllegalStateException("Ambas cuentas deben estar activas para realizar una transferencia.");
        }

        if (!origen.hasSufficientBalance(monto)) {
            throw new IllegalStateException("Saldo insuficiente en la cuenta de origen.");
        }

        Transfer transfer = new Transfer();
        transfer.setSourceAccountNumber(cuentaOrigenNum);
        transfer.setDestinationAccountNumber(cuentaDestinoNum);
        transfer.setAmount(monto);
        transfer.setCreationDate(LocalDateTime.now());
        transfer.setCreatorUserId(idUsuario);

        if (origen.getHolderIdentification().equals(destino.getHolderIdentification())) {
            origen.setCurrentBalance(origen.getCurrentBalance().subtract(monto));
            destino.setCurrentBalance(destino.getCurrentBalance().add(monto));
            accountRepository.save(origen);
            accountRepository.save(destino);
            transfer.setStatus(TransferStatus.EXECUTED);
        } else {
            transfer.setStatus(TransferStatus.WAITING_FOR_APPROVAL);
        }

        Transfer saved = transferRepository.save(transfer);

        Map<String, Object> detalles = new HashMap<>();
        detalles.put("monto", monto);
        detalles.put("origen", cuentaOrigenNum);
        detalles.put("destino", cuentaDestinoNum);
        detalles.put("estado", saved.getStatus().toString());

        bitacoraService.registrarOperacion("Creacion_Transferencia", idUsuario, 
                "CLIENTE", saved.getId().toString(), detalles);

        return saved;
    }
}