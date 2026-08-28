package application.infrastructure.repositories;

import application.domain.models.Transfer;
import application.domain.valueObjects.TransferStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransferRepository extends JpaRepository<Transfer, Long> {

    List<Transfer> findByStatusAndCreationDateBefore(TransferStatus status, LocalDateTime dateTime);

}