package com.fstechspace.fsstore.category.dto;

import java.time.LocalDateTime;

public record CategoryResponse(
    Long id,
    String name,
    String description,
    Long version,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
}
