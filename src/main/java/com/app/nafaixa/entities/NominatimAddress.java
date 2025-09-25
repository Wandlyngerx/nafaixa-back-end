package com.app.nafaixa.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NominatimAddress {
    private String city;
    private String state_district;
    private String state;
    private String ISO3166_2_lvl4;
    private String postcode;
    private String country;
    private String country_code;
}
