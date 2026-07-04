// package com.consolidation.dto;

// import lombok.Data;
// import lombok.Builder;
// import lombok.NoArgsConstructor;
// import lombok.AllArgsConstructor;

// import java.util.List;

// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// public class ReportResponse {

//     private boolean success;
//     private String message;
//     private ReportFilterRequest appliedFilters;
//     private List<ReportRowDto> data;
//     private int totalRows;
//     private String generatedAt;
// }

package com.consolidation.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportResponse {

    private boolean success;
    private String message;
    private ReportFilterRequest appliedFilters;
    private List<ReportRowDto> data;
    private int totalRows;
    private String generatedAt;
}
