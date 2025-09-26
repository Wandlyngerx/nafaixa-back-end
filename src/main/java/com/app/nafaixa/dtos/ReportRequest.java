package com.app.nafaixa.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ReportRequest(@NotBlank String title, @NotBlank String description, @NotNull double lat, @NotNull double lon) {
}
