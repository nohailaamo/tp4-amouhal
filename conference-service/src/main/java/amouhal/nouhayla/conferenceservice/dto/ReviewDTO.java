package amouhal.nouhayla.conferenceservice.dto;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewDTO {
    private Long id;
    private LocalDate date;
    private String comment;
    private int rating;
}
