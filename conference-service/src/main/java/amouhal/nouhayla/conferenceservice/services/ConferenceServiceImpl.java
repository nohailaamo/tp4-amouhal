package amouhal.nouhayla.conferenceservice.services;

import amouhal.nouhayla.conferenceservice.dto.ConferenceDTO;
import amouhal.nouhayla.conferenceservice.entities.Conference;
import amouhal.nouhayla.conferenceservice.mappers.ConferenceMapper;
import amouhal.nouhayla.conferenceservice.repositories.ConferenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConferenceServiceImpl implements ConferenceService {

    @Autowired
    private ConferenceRepository conferenceRepository;

    @Autowired
    private ConferenceMapper conferenceMapper;

    @Override
    public List<ConferenceDTO> getAll() {
        return conferenceRepository.findAll()
                .stream()
                .map(conferenceMapper::toDTO)
                .toList();
    }

    @Override
    public ConferenceDTO getById(Long id) {
        Conference conf = conferenceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conference not found"));
        return conferenceMapper.toDTO(conf);
    }

    @Override
    public ConferenceDTO create(ConferenceDTO dto) {
        Conference entity = conferenceMapper.toEntity(dto);
        entity.setId(null);
        Conference saved = conferenceRepository.save(entity);
        return conferenceMapper.toDTO(saved);
    }

    @Override
    public ConferenceDTO update(Long id, ConferenceDTO dto) {
        Conference existing = conferenceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conference not found"));

        existing.setTitle(dto.getTitle());
        existing.setType(dto.getType());
        existing.setDate(dto.getDate());
        existing.setDuration(dto.getDuration());
        existing.setRegistrationsCount(dto.getRegistrationsCount());
        existing.setScore(dto.getScore());

        Conference saved = conferenceRepository.save(existing);
        return conferenceMapper.toDTO(saved);
    }

    @Override
    public void delete(Long id) {
        conferenceRepository.deleteById(id);
    }
}
