package application.services;

import application.domain.models.nosql.BitacoraDocument;
import application.infrastructure.repositories.BitacoraRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class BitacoraService {

    private final BitacoraRepository bitacoraRepository;

    public BitacoraService(BitacoraRepository bitacoraRepository) {
        this.bitacoraRepository = bitacoraRepository;
    }

    public void registrarOperacion(String tipoOperacion, Long idUsuario, String rolUsuario, 
                                   String idProductoAfectado, Map<String, Object> detalles) {
        BitacoraDocument registro = new BitacoraDocument();
        registro.setTipoOperacion(tipoOperacion);
        registro.setFechaHoraOperacion(LocalDateTime.now());
        registro.setIdUsuario(idUsuario);
        registro.setRolUsuario(rolUsuario);
        registro.setIdProductoAfectado(idProductoAfectado);
        registro.setDatosDetalle(detalles);

        bitacoraRepository.save(registro);
    }
}