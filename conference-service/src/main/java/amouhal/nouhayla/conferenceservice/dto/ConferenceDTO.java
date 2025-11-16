package amouhal.nouhayla.conferenceservice.dto;

import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConferenceDTO {
    private Long id;
    private String title;
    private String type;
    private LocalDate date;
    private int duration;
    private int registrationsCount;
    private double score;
    private List<ReviewDTO> reviews;
}
