// package com.consolidation.dto;

// import lombok.Data;
// import lombok.NoArgsConstructor;
// import lombok.AllArgsConstructor;

// @Data
// @NoArgsConstructor
// @AllArgsConstructor
// public class ReportFilterRequest {

//     // Report Type: "01 - Consolidation Baseline"
//     private String reportType;

//     // Group Type: "Allgroup", "Regulargroup", "Defunct Group"
//     private String groupType;

//     // Month range
//     private String monthFrom;
//     private String monthTo;

//     // Fast (Federation type)
//     private String fast;

//     // Backdate and report generate date
//     private String backDate;
//     private String reportGenerateDate;

//     // Report Type: "Daily", "Weekly", "Monthly"
//     private String reportPeriodType;

//     // Institution Type: "DataViz"
//     private String institutionType;

//     // Branch Type: "Dhanam", "Jeevidam"
//     private String branchType;
// }

package com.consolidation.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportFilterRequest {

    // Report Type: "01 - Consolidation Baseline"
    private String reportType;

    // Group Type: "Allgroup", "Regulargroup", "Defunct Group"
    private String groupType;

    // Month range
    private String monthFrom;
    private String monthTo;

    // Fast (Federation type)
    private String fast;

    // Backdate and report generate date
    private String backDate;
    private String reportGenerateDate;

    // Report Type: "Daily", "Weekly", "Monthly"
    private String reportPeriodType;

    // Institution Type: "DataViz"
    private String institutionType;

    // Branch Type: "Dhanam", "Jeevidam"
    private String branchType;

    /**
     * Resolve the "As on" date (typically year-end before the period starts,
     * e.g. 31-March) and the Add/Drop window [fromDate, toDate] using the
     * monthFrom/monthTo names plus the year embedded in reportGenerateDate.
     * <p>
     * Example: monthFrom="April", monthTo="March", reportGenerateDate="2026-06-30"
     * → asOnDate = 2026-03-31, fromDate = 2026-04-01, toDate = reportGenerateDate
     */

    public java.time.LocalDate resolveAsOnDate() {
        int year = resolveBaseYear();
        int fromMonthNum = monthNameToNumber(monthFrom);
        // "As on" date = last day of the month BEFORE monthFrom, in the correct year
        java.time.YearMonth priorMonth = java.time.YearMonth.of(year, fromMonthNum).minusMonths(1);
        return priorMonth.atEndOfMonth();
    }

    public java.time.LocalDate resolveFromDate() {
        int year = resolveBaseYear();
        int fromMonthNum = monthNameToNumber(monthFrom);
        return java.time.LocalDate.of(year, fromMonthNum, 1);
    }

    public java.time.LocalDate resolveToDate() {
        // The "to" date of the Add/Drop window is simply the report generate date,
        // since that represents "as on today" for the running fiscal period.
        if (reportGenerateDate != null && !reportGenerateDate.isBlank()) {
            return java.time.LocalDate.parse(reportGenerateDate);
        }
        return java.time.LocalDate.now();
    }

    private int resolveBaseYear() {
        if (reportGenerateDate != null && !reportGenerateDate.isBlank()) {
            return java.time.LocalDate.parse(reportGenerateDate).getYear();
        }
        return java.time.LocalDate.now().getYear();
    }

    private int monthNameToNumber(String monthName) {
        if (monthName == null) return 4; // default April
        return switch (monthName.trim().toLowerCase()) {
            case "january" -> 1;
            case "february" -> 2;
            case "march" -> 3;
            case "april" -> 4;
            case "may" -> 5;
            case "june" -> 6;
            case "july" -> 7;
            case "august" -> 8;
            case "september" -> 9;
            case "october" -> 10;
            case "november" -> 11;
            case "december" -> 12;
            default -> 4;
        };
    }
}


