package application.services;

import application.domain.models.Transfer;
import application.domain.valueObjects.TransferStatus;
import application.infrastructure.repositories.TransferRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TransferExpirationScheduler {

    private final TransferRepository transferRepository;
    private final BitacoraService bitacoraService;

    public TransferExpirationScheduler(TransferRepository transferRepository, BitacoraService bitacoraService) {
        this.transferRepository = transferRepository;
        this.bitacoraService = bitacoraService;
    }

    // Se ejecuta automaticamente cada 5 minutos
    @Scheduled(fixedRate = 300000)
    @Transactional
    public void verificarTransferenciasVencidas() {
        LocalDateTime tiempoLimite = LocalDateTime.now().minusMinutes(60);

        List<Transfer> pendientes = transferRepository.findByStatusAndCreationDateBefore(
                TransferStatus.WAITING_FOR_APPROVAL, tiempoLimite);

        for (Transfer t : pendientes) {
            t.setStatus(TransferStatus.EXPIRED);
            transferRepository.save(t);

            Map<String, Object> detalle = new HashMap<>();
            detalle.put("motivo", "Vencida automáticamente tras 60 minutos sin aprobación");
            detalle.put("fechaVencimiento", LocalDateTime.now().toString());

            bitacoraService.registrarOperacion("Vencimiento_Transferencia", t.getCreatorUserId(), 
                    "SISTEMA_CRON", t.getId().toString(), detalle);
        }
    }
}