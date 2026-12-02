package com.example.demo.controllers;

import com.example.demo.dto.SprintReportDTO;
import com.example.demo.services.ReportingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/reporting")
@RequiredArgsConstructor
public class ReportingController {

    private final ReportingService reportingService;

    @GetMapping("/sprints")
    public List<SprintReportDTO> getRapports() {
        return reportingService.getSprintReports();
    }
}