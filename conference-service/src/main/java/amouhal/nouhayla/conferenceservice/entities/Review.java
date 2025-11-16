package amouhal.nouhayla.conferenceservice.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "reviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private String comment;
    private int rating;

    @ManyToOne
    @JoinColumn(name = "conference_id")
    @JsonBackReference             // <-- côté "enfant"
    private Conference conference;
}
