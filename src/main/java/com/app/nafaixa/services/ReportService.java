package com.app.nafaixa.services;

import com.app.nafaixa.dtos.*;
import com.app.nafaixa.entities.Address;
import com.app.nafaixa.entities.Report;
import com.app.nafaixa.entities.User;
import com.app.nafaixa.repositories.ReportRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ReportService {

    @Autowired
    private ReportRepository reportRepository;

    @Autowired
    private GeoService geoService;

    @Autowired
    private S3Service s3Service;

    public ReportResponse save(String reportReques, MultipartFile file, User user) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        ReportRequest reportRequest = mapper.readValue(reportReques, ReportRequest.class);

        String urlImage = s3Service.uploadFile(file);


        NominatimResponse nominatimAddress = geoService.getFullAddress(reportRequest.lat(), reportRequest.lon());



        Address address = new Address();
        address.setCity(nominatimAddress.getAddress().getCity());
        address.setStreet(nominatimAddress.getDisplay_name().split(",")[0]);
        address.setLat(reportRequest.lat());
        address.setLon(reportRequest.lon());

        Report report = new Report();
        report.setTitle(reportRequest.title());
        report.setDescription(reportRequest.description());
        report.setUser(user);
        report.setAddress(address);
        report.setUrlImage(urlImage);


         Report r = this.reportRepository.save(report);
        return new ReportResponse(r.getId(),r.getTitle(),r.getDescription(),r.getUrlImage(),r.getAddress());
    }

    public List<Report> findAllByUser(User user){
        return this.reportRepository.findByUserId(user.getId());
    }

    public List<Report> findAll(){
        return this.reportRepository.findAll();
    }

    public ReportExistResponse existReport(GeoLocRequest geoLoc){

        String street = geoService.getStreet(geoLoc.lat(), geoLoc.lon());

        if (reportRepository.existsByAddress_Street(street)){
            return new ReportExistResponse(true);
        }
        return new ReportExistResponse(false);

    }
}
