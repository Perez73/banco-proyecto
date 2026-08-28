package application.controllers;

import application.domain.models.Transfer;
import application.services.TransferService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/transferencias")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping
    public ResponseEntity<Transfer> realizarTransferencia(
            @RequestParam String origen,
            @RequestParam String destino,
            @RequestParam BigDecimal monto,
            @RequestParam Long idUsuario) {
        
        Transfer nuevaTransferencia = transferService.crearTransferencia(origen, destino, monto, idUsuario);
        return ResponseEntity.ok(nuevaTransferencia);
    }
}