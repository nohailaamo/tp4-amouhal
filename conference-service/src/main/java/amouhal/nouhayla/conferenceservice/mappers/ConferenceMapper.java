package amouhal.nouhayla.conferenceservice.mappers;

import amouhal.nouhayla.conferenceservice.dto.*;
import amouhal.nouhayla.conferenceservice.entities.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ConferenceMapper {

    public ConferenceDTO toDTO(Conference entity) {
        if (entity == null) return null;

        ConferenceDTO dto = new ConferenceDTO();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setType(entity.getType());
        dto.setDate(entity.getDate());
        dto.setDuration(entity.getDuration());
        dto.setRegistrationsCount(entity.getRegistrationsCount());
        dto.setScore(entity.getScore());

        if (entity.getReviews() != null) {
            dto.setReviews(
                    entity.getReviews().stream()
                            .map(this::toDTO)
                            .toList()
            );
        }

        return dto;
    }

    public ReviewDTO toDTO(Review review) {
        if (review == null) return null;

        ReviewDTO dto = new ReviewDTO();
        dto.setId(review.getId());
        dto.setDate(review.getDate());
        dto.setComment(review.getComment());
        dto.setRating(review.getRating());
        return dto;
    }

    public Conference toEntity(ConferenceDTO dto) {
        if (dto == null) return null;

        Conference conference = new Conference();
        conference.setId(dto.getId());
        conference.setTitle(dto.getTitle());
        conference.setType(dto.getType());
        conference.setDate(dto.getDate());
        conference.setDuration(dto.getDuration());
        conference.setRegistrationsCount(dto.getRegistrationsCount());
        conference.setScore(dto.getScore());

        if (dto.getReviews() != null) {
            conference.setReviews(
                    dto.getReviews().stream()
                            .map(r -> toEntity(r, conference))
                            .toList()
            );
        }

        return conference;
    }

    public Review toEntity(ReviewDTO dto, Conference conference) {
        if (dto == null) return null;

        Review review = new Review();
        review.setId(dto.getId());
        review.setDate(dto.getDate());
        review.setComment(dto.getComment());
        review.setRating(dto.getRating());
        review.setConference(conference);
        return review;
    }
}
