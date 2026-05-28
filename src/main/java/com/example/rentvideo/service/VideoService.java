package com.rentvideo.service;

import com.rentvideo.entity.Video;
import com.rentvideo.exception.ResourceNotFoundException;
import com.rentvideo.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VideoService {

    private final VideoRepository videoRepository;

    public List<Video> getAllVideos() {

        return videoRepository.findAll();
    }

    public Video getVideoById(Long id) {

        return videoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Video not found"
                        ));
    }

    public Video createVideo(Video video) {

        return videoRepository.save(video);
    }

    public Video updateVideo(Long id, Video updatedVideo) {

        Video video = getVideoById(id);

        video.setTitle(updatedVideo.getTitle());
        video.setDirector(updatedVideo.getDirector());
        video.setGenre(updatedVideo.getGenre());
        video.setAvailable(updatedVideo.isAvailable());

        return videoRepository.save(video);
    }

    public void deleteVideo(Long id) {

        Video video = getVideoById(id);

        videoRepository.delete(video);
    }
}