package com.rentvideo;

import com.rentvideo.entity.*;
import com.rentvideo.exception.RentalLimitExceededException;
import com.rentvideo.repository.RentalRepository;
import com.rentvideo.repository.UserRepository;
import com.rentvideo.repository.VideoRepository;
import com.rentvideo.service.RentalService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RentalServiceTest {

    @Mock
    private RentalRepository rentalRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private VideoRepository videoRepository;

    @InjectMocks
    private RentalService rentalService;

    @Test
    void testRentVideoLimitExceeded() {

        User user = User.builder()
                .id(1L)
                .email("test@gmail.com")
                .role(Role.CUSTOMER)
                .build();

        Video video = Video.builder()
                .id(1L)
                .title("Inception")
                .build();

        when(userRepository.findByEmail(user.getEmail()))
                .thenReturn(Optional.of(user));

        when(videoRepository.findById(video.getId()))
                .thenReturn(Optional.of(video));

        when(rentalRepository.countByUserAndActiveTrue(user))
                .thenReturn(2L);

        assertThrows(
                RentalLimitExceededException.class,
                () -> rentalService.rentVideo(
                        video.getId(),
                        user.getEmail()
                )
        );
    }
}