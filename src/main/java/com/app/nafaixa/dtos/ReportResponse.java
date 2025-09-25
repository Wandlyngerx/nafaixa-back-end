package com.app.nafaixa.dtos;

import com.app.nafaixa.entities.Address;

public record ReportResponse(Long id, String title, String description, String urlImage, Address address) {
}
