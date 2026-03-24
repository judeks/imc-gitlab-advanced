package tech.chillo.imc;


import org.springframework.data.mongodb.repository.MongoRepository;

public interface ImcRepository extends MongoRepository<Imc, String> {
}
