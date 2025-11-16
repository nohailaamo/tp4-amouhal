package amouhal.nouhayla.keynoteservice.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "keynotes")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class keynote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String functionTitle;

}
