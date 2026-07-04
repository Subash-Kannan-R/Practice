// package com.consolidation.config;

// import com.consolidation.dto.ReportResponse;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.ExceptionHandler;
// import org.springframework.web.bind.annotation.RestControllerAdvice;
// import lombok.extern.slf4j.Slf4j;

// import java.util.ArrayList;

// @RestControllerAdvice
// @Slf4j
// public class GlobalExceptionHandler {

//     @ExceptionHandler(Exception.class)
//     public ResponseEntity<ReportResponse> handleGenericException(Exception ex) {
//         log.error("Unhandled exception: {}", ex.getMessage(), ex);

//         ReportResponse response = ReportResponse.builder()
//                 .success(false)
//                 .message("Server error: " + ex.getMessage())
//                 .data(new ArrayList<>())
//                 .totalRows(0)
//                 .build();

//         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
//     }
// }

package com.consolidation.config;

import com.consolidation.dto.ReportResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ReportResponse> handleGenericException(Exception ex) {
        log.error("Unhandled exception: {}", ex.getMessage(), ex);

        ReportResponse response = ReportResponse.builder()
                .success(false)
                .message("Server error: " + ex.getMessage())
                .data(new ArrayList<>())
                .totalRows(0)
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
