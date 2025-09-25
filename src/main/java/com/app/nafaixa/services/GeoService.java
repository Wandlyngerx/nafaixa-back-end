package com.app.nafaixa.services;

import com.app.nafaixa.dtos.NominatimResponse;
import com.app.nafaixa.entities.NominatimAddress;
import com.app.nafaixa.exceptions.custom.ExternalException;
import com.app.nafaixa.exceptions.custom.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Service
public class GeoService {

    private final RestClient restClient;

    public GeoService(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("https://nominatim.openstreetmap.org").build();
    }

    public String getAddress(double lat, double lon) {
        NominatimResponse response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/reverse")
                        .queryParam("lat", lat)
                        .queryParam("lon", lon)
                        .queryParam("format", "json")
                        .build())
                .retrieve()
                .body(NominatimResponse.class);

        if (response != null && response.getAddress() != null) {
            NominatimAddress address = response.getAddress();
            return "Cidade: " + address.getCity() + ", Estado: " + address.getState() + ", País: " + address.getCountry();
        } else {
            throw new NotFoundException( "Endereço não encontrado");}
    }

    public NominatimResponse getFullAddress(double lat, double lon) {
        try{
            return restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/reverse")
                            .queryParam("lat", lat)
                            .queryParam("lon", lon)
                            .queryParam("format", "json")
                            .build())
                    .retrieve()
                    .body(NominatimResponse.class);
        }catch (RestClientException e){
            throw new ExternalException("erro ao consultar api nominatim" + e.getMessage());
        }

    }


    public String  getStreet(double lat, double lon){
        NominatimResponse nominatimResponse = getFullAddress( lat, lon);
         return nominatimResponse.getDisplay_name().split(",")[0];

    }

}