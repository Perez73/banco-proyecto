package application.infrastructure.repositories;

import application.domain.models.nosql.BitacoraDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BitacoraRepository extends MongoRepository<BitacoraDocument, String> {
}