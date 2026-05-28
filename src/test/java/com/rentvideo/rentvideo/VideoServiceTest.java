package com.rentvideo;

import com.rentvideo.entity.Video;
import com.rentvideo.repository.VideoRepository;
import com.rentvideo.service.VideoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class VideoServiceTest {

    @Mock
    private VideoRepository videoRepository;

    @InjectMocks
    private VideoService videoService;

    @Test
    void testGetAllVideos() {

        List<Video> videos = List.of(
                Video.builder()
                        .id(1L)
                        .title("Inception")
                        .director("Christopher Nolan")
                        .genre("Sci-Fi") 
                        .available(true)
                        .build()
        );

        when(videoRepository.findAll()).thenReturn(videos);

        List<Video> result = videoService.getAllVideos();

        assertEquals(1, result.size());
        assertEquals("Inception", result.get(0).getTitle());
    }
}