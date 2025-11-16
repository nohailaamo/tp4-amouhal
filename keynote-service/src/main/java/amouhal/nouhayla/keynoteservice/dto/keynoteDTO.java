package amouhal.nouhayla.keynoteservice.dto;

import jakarta.persistence.Entity;
import lombok.*;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class keynoteDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String functionTitle;
}
