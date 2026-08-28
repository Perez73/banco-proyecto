package application.domain.models.nosql;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@Document(collection = "bitacora_operaciones")
public class BitacoraDocument {

    @Id
    private String id;
    private String tipoOperacion;
    private LocalDateTime fechaHoraOperacion;
    private Long idUsuario;
    private String rolUsuario;
    private String idProductoAfectado;
    private Map<String, Object> datosDetalle;
}