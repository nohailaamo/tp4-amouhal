package amouhal.nouhayla.conferenceservice.services;

import amouhal.nouhayla.conferenceservice.dto.ConferenceDTO;

import java.util.List;

public interface ConferenceService {
    List<ConferenceDTO> getAll();
    ConferenceDTO getById(Long id);
    ConferenceDTO create(ConferenceDTO dto);
    ConferenceDTO update(Long id, ConferenceDTO dto);
    void delete(Long id);
}
