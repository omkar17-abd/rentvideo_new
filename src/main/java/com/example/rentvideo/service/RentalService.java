package com.rentvideo.service;

import com.rentvideo.entity.Rental;
import com.rentvideo.entity.User;
import com.rentvideo.entity.Video;
import com.rentvideo.exception.RentalLimitExceededException;
import com.rentvideo.exception.ResourceNotFoundException;
import com.rentvideo.exception.UnauthorizedActionException;
import com.rentvideo.repository.RentalRepository;
import com.rentvideo.repository.UserRepository;
import com.rentvideo.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RentalService {

    private final RentalRepository rentalRepository;

    private final UserRepository userRepository;

    private final VideoRepository videoRepository;

    public void rentVideo(Long videoId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        ));

        Video video = videoRepository.findById(videoId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Video not found"
                        ));

        long activeRentals =
                rentalRepository.countByUserAndActiveTrue(user);

        if (activeRentals >= 2) {

            throw new RentalLimitExceededException(
                    "Maximum 2 active rentals allowed"
            );
        }

        Rental rental = Rental.builder()
                .user(user)
                .video(video)
                .rentedAt(LocalDateTime.now())
                .active(true)
                .build();

        rentalRepository.save(rental);
    }

    public void returnVideo(Long videoId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        ));

        Video video = videoRepository.findById(videoId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Video not found"
                        ));

        Rental rental = rentalRepository
                .findByUserAndVideoAndActiveTrue(user, video)
                .orElseThrow(() ->
                        new UnauthorizedActionException(
                                "Rental not found"
                        ));

        rental.setReturnedAt(LocalDateTime.now());
        rental.setActive(false);

        rentalRepository.save(rental);
    }

    public List<Rental> getUserRentals(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        ));

        return rentalRepository.findByUser(user);
    }
}