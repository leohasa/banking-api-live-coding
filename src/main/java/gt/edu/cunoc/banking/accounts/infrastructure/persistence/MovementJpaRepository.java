package gt.edu.cunoc.banking.accounts.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MovementJpaRepository extends JpaRepository<MovementJpaEntity, Long> {
}
