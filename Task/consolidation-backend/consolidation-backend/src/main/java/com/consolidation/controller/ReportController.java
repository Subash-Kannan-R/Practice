// package com.consolidation.controller;

// import com.consolidation.dto.ReportFilterRequest;
// import com.consolidation.dto.ReportResponse;
// import com.consolidation.model.Federation;
// import com.consolidation.service.ReportService;
// import lombok.RequiredArgsConstructor;
// import lombok.extern.slf4j.Slf4j;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;


// @RestController
// @RequestMapping("/api/consolidation")
// @RequiredArgsConstructor
// @Slf4j
// public class ReportController {

//     private final ReportService reportService;

//     /**
//      * Generate the consolidation report based on filter criteria
//      * POST /api/consolidation/generate-report
//      */
//     @PostMapping("/generate-report")
//     public ResponseEntity<ReportResponse> generateReport(@RequestBody ReportFilterRequest filter) {
//         log.info("Received report generation request: {}", filter);
//         ReportResponse response = reportService.generateReport(filter);

//         if (response.isSuccess()) {
//             return ResponseEntity.ok(response);
//         } else {
//             return ResponseEntity.internalServerError().body(response);
//         }
//     }

//     /**
//      * Get all federations - useful for dropdowns / debugging
//      * GET /api/consolidation/federations
//      */
//     @GetMapping("/federations")
//     public ResponseEntity<List<Federation>> getAllFederations() {
//         List<Federation> federations = reportService.getAllFederations();
//         return ResponseEntity.ok(federations);
//     }

//     /**
//      * Health check endpoint
//      * GET /api/consolidation/health
//      */
//     @GetMapping("/health")
//     public ResponseEntity<String> health() {
//         return ResponseEntity.ok("Consolidation backend is running");
//     }
// }

package com.consolidation.controller;

import com.consolidation.dto.ReportFilterRequest;
import com.consolidation.dto.ReportResponse;
import com.consolidation.model.Federation;
import com.consolidation.service.ReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consolidation")
@RequiredArgsConstructor
@Slf4j
public class ReportController {

    private final ReportService reportService;

    /**
     * Generate the consolidation report based on filter criteria
     * POST /api/consolidation/generate-report
     */
    @PostMapping("/generate-report")
    public ResponseEntity<ReportResponse> generateReport(@RequestBody ReportFilterRequest filter) {
        log.info("Received report generation request: {}", filter);
        ReportResponse response = reportService.generateReport(filter);

        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.internalServerError().body(response);
        }
    }

    /**
     * Get all federations - useful for dropdowns / debugging
     * GET /api/consolidation/federations
     */
    @GetMapping("/federations")
    public ResponseEntity<List<Federation>> getAllFederations() {
        List<Federation> federations = reportService.getAllFederations();
        return ResponseEntity.ok(federations);
    }

    /**
     * Health check endpoint
     * GET /api/consolidation/health
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Consolidation backend is running");
    }
}




