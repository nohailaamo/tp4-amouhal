package amouhal.nouhayla.keynoteservice.mappers;

import amouhal.nouhayla.keynoteservice.dto.keynoteDTO;
import amouhal.nouhayla.keynoteservice.entities.keynote;
import org.springframework.stereotype.Component;

@Component
public class KeynoteMapper {
    public keynoteDTO toDTO(keynote keynote) {
        if (keynote == null) return null;
        return keynoteDTO.builder()
                .id(keynote.getId())
                .firstName(keynote.getFirstName())
                .lastName(keynote.getLastName())
                .email(keynote.getEmail())
                .functionTitle(keynote.getFunctionTitle())
                .build();
    }
    public keynote toEntity(keynoteDTO keynoteDTO) {
        if (keynoteDTO == null) return null;
        return keynote.builder()
                .id(keynoteDTO.getId())
                .firstName(keynoteDTO.getFirstName())
                .lastName(keynoteDTO.getLastName())
                .email(keynoteDTO.getEmail())
                .functionTitle(keynoteDTO.getFunctionTitle())
                .build();
    }
}
