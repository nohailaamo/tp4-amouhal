package amouhal.nouhayla.keynoteservice.services;

import amouhal.nouhayla.keynoteservice.dto.keynoteDTO;

import java.util.List;

public interface KeynoteService {
    List<keynoteDTO> getAllKeynotes();
    keynoteDTO getKeynoteById(Long id);
    keynoteDTO createKeynote(keynoteDTO keynoteDTO);
    keynoteDTO updateKeynote(Long id, keynoteDTO keynoteDTO);
    void deleteKeynote(Long id);
}
