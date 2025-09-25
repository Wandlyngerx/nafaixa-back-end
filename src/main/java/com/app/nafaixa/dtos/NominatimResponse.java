package com.app.nafaixa.dtos;


import com.app.nafaixa.entities.NominatimAddress;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NominatimResponse {

    private String display_name;

    private NominatimAddress address;
}
