package com.akshay.StoreMaster.dto;

public record AuthResponseDTO(
        String token,
        String tokenType
) {
}
