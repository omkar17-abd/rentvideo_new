package com.rentvideo.controller;

import com.rentvideo.entity.Rental;
import com.rentvideo.service.RentalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RentalController {

    private final RentalService rentalService;

    @PostMapping("/videos/{videoId}/rent")
    public ResponseEntity<String> rentVideo(
            @PathVariable Long videoId,
            Principal principal
    ) {

        rentalService.rentVideo(videoId, principal.getName());

        return ResponseEntity.ok("Video rented successfully");
    }

    @PostMapping("/videos/{videoId}/return")
    public ResponseEntity<String> returnVideo(
            @PathVariable Long videoId,
            Principal principal
    ) {

        rentalService.returnVideo(videoId, principal.getName());

        return ResponseEntity.ok("Video returned successfully");
    }

    @GetMapping("/rentals/my")
    public ResponseEntity<List<Rental>> getMyRentals(
            Principal principal
    ) {

        return ResponseEntity.ok(
                rentalService.getUserRentals(principal.getName())
        );
    }
}
```
