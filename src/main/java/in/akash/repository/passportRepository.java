package in.akash.repository;

import in.akash.entity.Passport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface passportRepository extends JpaRepository<Passport,String> {

}
