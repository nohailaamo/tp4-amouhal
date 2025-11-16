package amouhal.nouhayla.keynoteservice.services;

import amouhal.nouhayla.keynoteservice.dto.keynoteDTO;
import amouhal.nouhayla.keynoteservice.entities.keynote;
import amouhal.nouhayla.keynoteservice.mappers.KeynoteMapper;
import amouhal.nouhayla.keynoteservice.repositories.KeynoteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class KeynoteServiceImpl implements KeynoteService {
    private final KeynoteRepository keynoteRepository;
    private final KeynoteMapper keynoteMapper;

    @Override
    public List<keynoteDTO> getAllKeynotes() {
        return keynoteRepository.findAll()
                .stream()
                .map(keynoteMapper::toDTO)
                .toList();
    }

    @Override
    public keynoteDTO getKeynoteById(Long id) {
        keynote keynote = keynoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Keynote not found"));
        return keynoteMapper.toDTO(keynote);
    }

    @Override
    public keynoteDTO createKeynote(keynoteDTO keynoteDTO) {
        keynote entity = keynoteMapper.toEntity(keynoteDTO);
        entity.setId(null);
        keynote saved = keynoteRepository.save(entity);
        return keynoteMapper.toDTO(saved);
    }

    @Override
    public keynoteDTO updateKeynote(Long id, keynoteDTO keynoteDTO) {
        keynote existing = keynoteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Keynote not found"));
        existing.setFirstName(keynoteDTO.getFirstName());
        existing.setLastName(keynoteDTO.getLastName());
        existing.setEmail(keynoteDTO.getEmail());
        existing.setFunctionTitle(keynoteDTO.getFunctionTitle());
        keynote saved = keynoteRepository.save(existing);
        return keynoteMapper.toDTO(saved);
    }

    @Override
    public void deleteKeynote(Long id) {
        keynoteRepository.deleteById(id);
    }
}
