package com.rentvideo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class RentalResponse {

    private Long rentalId;

    private String videoTitle;

    private LocalDateTime rentedAt;

    private boolean active;
}
```
