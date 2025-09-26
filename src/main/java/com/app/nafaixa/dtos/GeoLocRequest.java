package com.app.nafaixa.dtos;

import jakarta.validation.constraints.NotNull;


public record GeoLocRequest(@NotNull double lat, @NotNull double lon) {
}
