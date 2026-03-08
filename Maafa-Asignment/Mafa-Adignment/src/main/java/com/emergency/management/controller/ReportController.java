package com.emergency.management.controller;

import com.emergency.management.entity.Report;
import com.emergency.management.entity.User;
import com.emergency.management.repository.ReportRepository;
import com.emergency.management.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*")
public class ReportController {

    @Autowired
    private ReportRepository reportRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Report> getReportById(@PathVariable Long id) {
        Optional<Report> report = reportRepository.findById(id);
        return report.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Report> createReport(@Valid @RequestBody Report report) {
        if (report.getUser() != null && report.getUser().getUserId() != null) {
            Optional<User> user = userRepository.findById(report.getUser().getUserId());
            user.ifPresent(report::setUser);
        }
        if (report.getDateCreated() == null) {
            report.setDateCreated(LocalDateTime.now());
        }
        Report savedReport = reportRepository.save(report);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedReport);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Report> updateReport(@PathVariable Long id, @Valid @RequestBody Report reportDetails) {
        return reportRepository.findById(id)
                .map(report -> {
                    report.setTitle(reportDetails.getTitle());
                    report.setDescription(reportDetails.getDescription());
                    if (reportDetails.getUser() != null && reportDetails.getUser().getUserId() != null) {
                        Optional<User> user = userRepository.findById(reportDetails.getUser().getUserId());
                        user.ifPresent(report::setUser);
                    }
                    return ResponseEntity.ok(reportRepository.save(report));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        return reportRepository.findById(id)
                .map(report -> {
                    reportRepository.delete(report);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public List<Report> getReportsByUser(@PathVariable Long userId) {
        return reportRepository.findByUserUserId(userId);
    }

    @GetMapping("/search")
    public List<Report> searchReports(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        if (startDate != null && endDate != null) {
            return reportRepository.findByDateRange(startDate, endDate);
        } else if (title != null) {
            return reportRepository.findByTitleContaining(title);
        }
        return reportRepository.findAll();
    }
}
