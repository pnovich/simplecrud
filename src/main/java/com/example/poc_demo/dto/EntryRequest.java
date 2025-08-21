package com.example.poc_demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntryRequest {

    private String notes;

    private Boolean isActive = true;

    @NotBlank(message = "User UID is required")
    private String userUid;
}
