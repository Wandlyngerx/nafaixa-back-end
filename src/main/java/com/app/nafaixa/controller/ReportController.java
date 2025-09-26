package com.app.nafaixa.controller;

import com.app.nafaixa.dtos.ReportRequest;
import com.app.nafaixa.dtos.ReportResponse;
import com.app.nafaixa.dtos.UserRequest;
import com.app.nafaixa.entities.Report;
import com.app.nafaixa.entities.User;
import com.app.nafaixa.services.ReportService;
import com.app.nafaixa.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @PostMapping
    public ResponseEntity<ReportResponse> saveReport(@Valid @RequestPart("data") ReportRequest reportRequest, @RequestPart("file") MultipartFile file, @AuthenticationPrincipal User user) {
        ;
        return ResponseEntity.ok().body(this.reportService.save(reportRequest, file, user));
    }

    @GetMapping
    public ResponseEntity<List<Report>> findAllReportsByUser(@AuthenticationPrincipal User user){
        return ResponseEntity.ok().body(this.reportService.findAllByUser(user));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Report>> findAllReportsMap(){
        return ResponseEntity.ok().body(this.reportService.findAll());
    }

}
