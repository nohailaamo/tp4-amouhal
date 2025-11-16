package amouhal.nouhayla.conferenceservice.repositories;

import amouhal.nouhayla.conferenceservice.entities.Conference;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConferenceRepository extends JpaRepository<Conference, Long> {
}
