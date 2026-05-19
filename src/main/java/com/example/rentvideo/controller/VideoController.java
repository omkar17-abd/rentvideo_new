package com.example.rentvideo.controller;

import com.example.rentvideo.dto.VideoRequest;
import com.example.rentvideo.entity.Video;
import com.example.rentvideo.service.VideoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/videos")
@RequiredArgsConstructor
public class VideoController {

    private final VideoService videoService;

    @GetMapping
    public List<Video> getAllVideos() {
        return videoService.getAll();
    }

    @PostMapping("/admin")
    public Video createVideo(@RequestBody VideoRequest request) {
        return videoService.create(request);
    }

    @DeleteMapping("/admin/{id}")
    public void deleteVideo(@PathVariable Long id) {
        videoService.delete(id);
    }
}