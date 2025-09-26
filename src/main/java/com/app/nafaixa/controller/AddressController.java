package com.app.nafaixa.controller;

import com.app.nafaixa.dtos.GeoLocRequest;
import com.app.nafaixa.dtos.NominatimResponse;
import com.app.nafaixa.dtos.ReportExistResponse;
import com.app.nafaixa.services.GeoService;
import com.app.nafaixa.services.ReportService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/address")
public class AddressController {

    @Autowired
    private GeoService geoService;

    @Autowired
    private ReportService reportService;



    @PostMapping("/exist")
    public ResponseEntity<ReportExistResponse> existsReport(@Valid @RequestBody GeoLocRequest geoLoc) {

         return ResponseEntity.ok().body( reportService.existReport(geoLoc));
    }

}
