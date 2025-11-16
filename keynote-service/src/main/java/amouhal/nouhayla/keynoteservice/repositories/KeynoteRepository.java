package amouhal.nouhayla.keynoteservice.repositories;

import amouhal.nouhayla.keynoteservice.entities.keynote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KeynoteRepository extends JpaRepository<keynote, Long> {
}
