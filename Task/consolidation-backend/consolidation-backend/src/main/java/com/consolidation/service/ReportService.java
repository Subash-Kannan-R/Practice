// package com.consolidation.service;

// import com.consolidation.dto.ReportFilterRequest;
// import com.consolidation.dto.ReportResponse;
// import com.consolidation.dto.ReportRowDto;
// import com.consolidation.model.Federation;
// import com.consolidation.repository.FederationRepository;
// import com.consolidation.repository.PanchayatRepository;
// import com.consolidation.repository.VillageRepository;
// import lombok.RequiredArgsConstructor;
// import lombok.extern.slf4j.Slf4j;
// import org.springframework.stereotype.Service;

// import java.time.LocalDate;
// import java.time.LocalDateTime;
// import java.time.Period;
// import java.time.format.DateTimeFormatter;
// import java.util.ArrayList;
// import java.util.List;

// @Service
// @RequiredArgsConstructor
// @Slf4j
// public class ReportService {

//     private final FederationRepository federationRepository;
//     private final PanchayatRepository panchayatRepository;
//     private final VillageRepository villageRepository;

//     /**
//      * Generate the Consolidation Baseline report
//      */
//     public ReportResponse generateReport(ReportFilterRequest filter) {
//         log.debug("Generating report with filters: {}", filter);

//         try {
//             // Fetch all federations from DB
//             List<Federation> federations = federationRepository.findAll();

//             // Get panchayat and village counts (global counts from DB queries)
//             long panchayatCount = panchayatRepository.countPanchayatWithVillage();
//             long villageCount = villageRepository.countVillageWherePancodeEqualsVilcode();

//             log.debug("Found {} federations, panchayat count={}, village count={}",
//                     federations.size(), panchayatCount, villageCount);

//             // Build report rows
//             List<ReportRowDto> rows = new ArrayList<>();
//             int siNo = 1;

//             for (Federation fed : federations) {
//                 ReportRowDto row = buildReportRow(siNo++, fed, panchayatCount, villageCount);
//                 rows.add(row);
//             }

//             String generatedAt = LocalDateTime.now()
//                     .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

//             return ReportResponse.builder()
//                     .success(true)
//                     .message("Report generated successfully")
//                     .appliedFilters(filter)
//                     .data(rows)
//                     .totalRows(rows.size())
//                     .generatedAt(generatedAt)
//                     .build();

//         } catch (Exception e) {
//             log.error("Error generating report: {}", e.getMessage(), e);
//             return ReportResponse.builder()
//                     .success(false)
//                     .message("Error generating report: " + e.getMessage())
//                     .data(new ArrayList<>())
//                     .totalRows(0)
//                     .build();
//         }
//     }

//     /**
//      * Build a single report row from a Federation entity
//      */
//     private ReportRowDto buildReportRow(int siNo, Federation fed,
//                                          long panchayatCount, long villageCount) {
//         // fedName: use fedname if not null, otherwise use blkname
//         String fedName = (fed.getFedname() != null && !fed.getFedname().isBlank())
//                 ? fed.getFedname()
//                 : fed.getBlkname();

//         // age: calculate from blkdate to today
//         Integer age = calculateAge(fed.getBlkdate());

//         // folderName: use the database name (fedcode as folder name)
//         String folderName = fed.CurrentDatabaseName();

//         return ReportRowDto.builder()
//                 .siNo(siNo)
//                 .folderName(folderName)
//                 .fedCode(fed.getFedcode())
//                 .fedName(fedName)
//                 .age(age)
//                 .panchayatCount(panchayatCount)
//                 .villageCount(villageCount)
//                 // Cluster columns - show 0
//                 .clusterAsOnMarch(0)
//                 .clusterAdd(0)
//                 .clusterDrop(0)
//                 .clusterAsOn04(0)
//                 // Regular Groups - show 0
//                 .regularGroupAsOnMarch(0)
//                 .regularGroupAdd(0)
//                 .regularGroupDrop(0)
//                 .regularGroupAsOn04(0)
//                 // Defunct Groups - show null
//                 .defunctGroupAdd(null)
//                 .defunctGroupMembers(null)
//                 // Total Members - show 0
//                 .totalMembers(0)
//                 // Regular Member - show null
//                 .regularMemberAsOnMarch(null)
//                 .regularMemberAdd(null)
//                 .regularMemberDrop(null)
//                 .regularMemberAsOn04(null)
//                 // Locked Member - show null
//                 .lockedMember(null)
//                 // Total Members second - show null
//                 .totalMembersSecond(null)
//                 .build();
//     }

//     /**
//      * Calculate age in years from a given date to today
//      */
//     private Integer calculateAge(LocalDate fromDate) {
//         if (fromDate == null) {
//             return null;
//         }
//         try {
//             LocalDate today = LocalDate.now();
//             return Period.between(fromDate, today).getYears();
//         } catch (Exception e) {
//             log.warn("Error calculating age from date {}: {}", fromDate, e.getMessage());
//             return null;
//         }
//     }

//     /**
//      * Fetch all federations for dropdown/reference
//      */
//     public List<Federation> getAllFederations() {
//         return federationRepository.findAll();
//     }
// }


// package com.consolidation.service;

// import com.consolidation.dto.ReportFilterRequest;
// import com.consolidation.dto.ReportResponse;
// import com.consolidation.dto.ReportRowDto;
// import com.consolidation.model.Federation;
// import com.consolidation.repository.FederationRepository;
// import com.consolidation.repository.PanchayatRepository;
// import com.consolidation.repository.VillageRepository;
// import lombok.RequiredArgsConstructor;
// import lombok.extern.slf4j.Slf4j;
// import org.springframework.stereotype.Service;

// import javax.sql.DataSource;
// import java.sql.Connection;
// import java.time.LocalDate;
// import java.time.LocalDateTime;
// import java.time.Period;
// import java.time.format.DateTimeFormatter;
// import java.util.ArrayList;
// import java.util.List;

// @Service
// @RequiredArgsConstructor
// @Slf4j
// public class ReportService {

//     private final FederationRepository federationRepository;
//     private final PanchayatRepository panchayatRepository;
//     private final VillageRepository villageRepository;
//     private final DataSource dataSource;

//     /**
//      * Generate the Consolidation Baseline report
//      */
//     public ReportResponse generateReport(ReportFilterRequest filter) {
//         log.debug("Generating report with filters: {}", filter);

//         try {
//             // Fetch all federations from DB
//             List<Federation> federations = federationRepository.findAll();

//             // Get panchayat and village counts (global counts from DB queries)
//             long panchayatCount = panchayatRepository.countPanchayatWithVillage();
//             long villageCount = villageRepository.countVillageWherePancodeEqualsVilcode();

//             // Get the actual current database/schema name (e.g. "2526KFUrbanSellur_FA")
//             String databaseName = getCurrentDatabaseName();

//             log.debug("Found {} federations, panchayat count={}, village count={}, db={}",
//                     federations.size(), panchayatCount, villageCount, databaseName);

//             // Build report rows
//             List<ReportRowDto> rows = new ArrayList<>();
//             int siNo = 1;

//             for (Federation fed : federations) {
//                 ReportRowDto row = buildReportRow(siNo++, fed, panchayatCount, villageCount, databaseName);
//                 rows.add(row);
//             }

//             String generatedAt = LocalDateTime.now()
//                     .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

//             return ReportResponse.builder()
//                     .success(true)
//                     .message("Report generated successfully")
//                     .appliedFilters(filter)
//                     .data(rows)
//                     .totalRows(rows.size())
//                     .generatedAt(generatedAt)
//                     .build();

//         } catch (Exception e) {
//             log.error("Error generating report: {}", e.getMessage(), e);
//             return ReportResponse.builder()
//                     .success(false)
//                     .message("Error generating report: " + e.getMessage())
//                     .data(new ArrayList<>())
//                     .totalRows(0)
//                     .build();
//         }
//     }

//     /**
//      * Build a single report row from a Federation entity
//      */
//     private ReportRowDto buildReportRow(int siNo, Federation fed,
//                                          long panchayatCount, long villageCount,
//                                          String databaseName) {
//         // fedName: use fedname if not null, otherwise use blkname
//         String fedName = (fed.getFedname() != null && !fed.getFedname().isBlank())
//                 ? fed.getFedname()
//                 : fed.getBlkname();

//         // age: calculate from blkdate to today
//         Integer age = calculateAge(fed.getBlkdate());

//         // folderName: the current database/schema name, e.g. "2526KFUrbanSellur_FA"
//         String folderName = databaseName;

//         return ReportRowDto.builder()
//                 .siNo(siNo)
//                 .folderName(folderName)
//                 .fedCode(fed.getFedcode())
//                 .fedName(fedName)
//                 .age(age)
//                 .panchayatCount(panchayatCount)
//                 .villageCount(villageCount)
//                 // Cluster columns - show 0
//                 .clusterAsOnMarch(0)
//                 .clusterAdd(0)
//                 .clusterDrop(0)
//                 .clusterAsOn04(0)
//                 // Regular Groups - show 0
//                 .regularGroupAsOnMarch(0)
//                 .regularGroupAdd(0)
//                 .regularGroupDrop(0)
//                 .regularGroupAsOn04(0)
//                 // Defunct Groups - show null
//                 .defunctGroupAdd(null)
//                 .defunctGroupMembers(null)
//                 // Total Members - show 0
//                 .totalMembers(0)
//                 // Regular Member - show null
//                 .regularMemberAsOnMarch(null)
//                 .regularMemberAdd(null)
//                 .regularMemberDrop(null)
//                 .regularMemberAsOn04(null)
//                 // Locked Member - show null
//                 .lockedMember(null)
//                 // Total Members second - show null
//                 .totalMembersSecond(null)
//                 .build();
//     }

//     /**
//      * Get the name of the currently connected database/schema.
//      * This reads it dynamically from the JDBC connection, so it always
//      * reflects the real DB you're pointed at (e.g. "2526KFUrbanSellur_FA").
//      */
//     private String getCurrentDatabaseName() {
//         try (Connection conn = dataSource.getConnection()) {
//             return conn.getCatalog();
//         } catch (Exception e) {
//             log.warn("Could not determine current database name: {}", e.getMessage());
//             return "Unknown";
//         }
//     }

//     /**
//      * Calculate age in years from a given date to today
//      */
//     private Integer calculateAge(LocalDate fromDate) {
//         if (fromDate == null) {
//             return null;
//         }
//         try {
//             LocalDate today = LocalDate.now();
//             return Period.between(fromDate, today).getYears();
//         } catch (Exception e) {
//             log.warn("Error calculating age from date {}: {}", fromDate, e.getMessage());
//             return null;
//         }
//     }

//     /**
//      * Fetch all federations for dropdown/reference
//      */
//     public List<Federation> getAllFederations() {
//         return federationRepository.findAll();
//     }
// }

// package com.consolidation.service;

// import com.consolidation.dto.ReportFilterRequest;
// import com.consolidation.dto.ReportResponse;
// import com.consolidation.dto.ReportRowDto;
// import com.consolidation.model.Federation;
// import com.consolidation.repository.ClusterRepository;
// import com.consolidation.repository.FederationRepository;
// import com.consolidation.repository.GrpDetailRepository;
// import com.consolidation.repository.MemberRepository;
// import com.consolidation.repository.PanchayatRepository;
// import com.consolidation.repository.VillageRepository;
// import lombok.RequiredArgsConstructor;
// import lombok.extern.slf4j.Slf4j;
// import org.springframework.stereotype.Service;

// import javax.sql.DataSource;
// import java.sql.Connection;
// import java.time.LocalDate;
// import java.time.LocalDateTime;
// import java.time.Period;
// import java.time.format.DateTimeFormatter;
// import java.util.ArrayList;
// import java.util.List;

// @Service
// @RequiredArgsConstructor
// @Slf4j
// public class ReportService {

//     private final FederationRepository federationRepository;
//     private final PanchayatRepository panchayatRepository;
//     private final VillageRepository villageRepository;
//     private final ClusterRepository clusterRepository;
//     private final GrpDetailRepository grpDetailRepository;
//     private final MemberRepository memberRepository;
//     private final DataSource dataSource;

//     /**
//      * Generate the Consolidation Baseline report
//      */
//     public ReportResponse generateReport(ReportFilterRequest filter) {
//         log.debug("Generating report with filters: {}", filter);

//         try {
//             // Resolve the date window from the filter (Month From/To + report generate date)
//             LocalDate asOnDate = filter.resolveAsOnDate();
//             LocalDate fromDate = filter.resolveFromDate();
//             LocalDate toDate = filter.resolveToDate();

//             log.debug("Resolved dates -> asOnDate={}, fromDate={}, toDate={}", asOnDate, fromDate, toDate);

//             // Fetch all federations from DB
//             List<Federation> federations = federationRepository.findAll();

//             // Get panchayat and village counts (global counts from DB queries)
//             long panchayatCount = panchayatRepository.countPanchayatWithVillage();
//             long villageCount = villageRepository.countVillageWherePancodeEqualsVilcode();

//             // Get the actual current database/schema name (e.g. "2526KFUrbanSellur_FA")
//             String databaseName = getCurrentDatabaseName();

//             log.debug("Found {} federations, panchayat count={}, village count={}, db={}",
//                     federations.size(), panchayatCount, villageCount, databaseName);

//             // Build report rows
//             List<ReportRowDto> rows = new ArrayList<>();
//             int siNo = 1;

//             for (Federation fed : federations) {
//                 ReportRowDto row = buildReportRow(siNo++, fed, panchayatCount, villageCount,
//                         databaseName, asOnDate, fromDate, toDate);
//                 rows.add(row);
//             }

//             String generatedAt = LocalDateTime.now()
//                     .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

//             return ReportResponse.builder()
//                     .success(true)
//                     .message("Report generated successfully")
//                     .appliedFilters(filter)
//                     .data(rows)
//                     .totalRows(rows.size())
//                     .generatedAt(generatedAt)
//                     .build();

//         } catch (Exception e) {
//             log.error("Error generating report: {}", e.getMessage(), e);
//             return ReportResponse.builder()
//                     .success(false)
//                     .message("Error generating report: " + e.getMessage())
//                     .data(new ArrayList<>())
//                     .totalRows(0)
//                     .build();
//         }
//     }

//     /**
//      * Build a single report row from a Federation entity, with all
//      * cluster / regular-group / defunct-group / member counts calculated
//      * live from the database for that federation's fedcode.
//      */
//     private ReportRowDto buildReportRow(int siNo, Federation fed,
//                                          long panchayatCount, long villageCount,
//                                          String databaseName,
//                                          LocalDate asOnDate, LocalDate fromDate, LocalDate toDate) {

//         String fedcode = fed.getFedcode();

//         // fedName: use fedname if not null, otherwise use blkname
//         String fedName = (fed.getFedname() != null && !fed.getFedname().isBlank())
//                 ? fed.getFedname()
//                 : fed.getBlkname();

//         // age: calculate from blkdate to today
//         Integer age = calculateAge(fed.getBlkdate());

//         // folderName: the current database/schema name, e.g. "2526KFUrbanSellur_FA"
//         String folderName = databaseName;

//         // ---------------- Cluster Details ----------------
//         long clusterAsOnMarch = clusterRepository.countAsOnDate(fedcode, asOnDate);
//         long clusterAdd = clusterRepository.countAdded(fedcode, fromDate, toDate);
//         long clusterDrop = clusterRepository.countDropped(fedcode, toDate);
//         long clusterAsOn04 = clusterAsOnMarch + clusterAdd - clusterDrop;

//         // ---------------- Regular Group Details ----------------
//         long regularAsOnMarch = grpDetailRepository.countRegularAsOnDate(fedcode, asOnDate);
//         long regularAdd = grpDetailRepository.countRegularAdded(fedcode, fromDate, toDate);
//         long regularDrop = grpDetailRepository.countRegularDropped(fedcode, toDate);
//         long regularAsOn04 = regularAsOnMarch + regularAdd - regularDrop;

//         // ---------------- Defunct Group Details ----------------
//         long defunctAdd = grpDetailRepository.countDefunctAdded(fedcode, fromDate, toDate);
//         long defunctMembers = grpDetailRepository.countDefunctGroupMembers(fedcode, asOnDate);

//         // ---------------- Member Details (Regular Member) ----------------
//         long regularMemberAsOnMarch = memberRepository.countAsOnDate(fedcode, asOnDate);
//         long regularMemberAdd = memberRepository.countAdded(fedcode, fromDate, toDate);
//         long regularMemberDrop = memberRepository.countDropped(fedcode, toDate);
//         long regularMemberAsOn04 = regularMemberAsOnMarch + regularMemberAdd - regularMemberDrop;

//         // ---------------- Totals ----------------
//         long totalMembers = memberRepository.countTotalMembers(fedcode, asOnDate);
//         long lockedMember = memberRepository.countLocked(fedcode, asOnDate);

//         return ReportRowDto.builder()
//                 .siNo(siNo)
//                 .folderName(folderName)
//                 .fedCode(fedcode)
//                 .fedName(fedName)
//                 .age(age)
//                 .panchayatCount(panchayatCount)
//                 .villageCount(villageCount)
//                 // Cluster columns
//                 .clusterAsOnMarch((int) clusterAsOnMarch)
//                 .clusterAdd((int) clusterAdd)
//                 .clusterDrop((int) clusterDrop)
//                 .clusterAsOn04((int) clusterAsOn04)
//                 // Regular Groups
//                 .regularGroupAsOnMarch((int) regularAsOnMarch)
//                 .regularGroupAdd((int) regularAdd)
//                 .regularGroupDrop((int) regularDrop)
//                 .regularGroupAsOn04((int) regularAsOn04)
//                 // Defunct Groups (Add, Members)
//                 .defunctGroupAdd((int) defunctAdd)
//                 .defunctGroupMembers((int) defunctMembers)
//                 // Total Members (overall, regular + defunct)
//                 .totalMembers((int) totalMembers)
//                 // Regular Member
//                 .regularMemberAsOnMarch((int) regularMemberAsOnMarch)
//                 .regularMemberAdd((int) regularMemberAdd)
//                 .regularMemberDrop((int) regularMemberDrop)
//                 .regularMemberAsOn04((int) regularMemberAsOn04)
//                 // Locked Member
//                 .lockedMember((int) lockedMember)
//                 // Total Members (second column) - same as totalMembers
//                 .totalMembersSecond((int) totalMembers)
//                 .build();
//     }

//     /**
//      * Get the name of the currently connected database/schema.
//      * This reads it dynamically from the JDBC connection, so it always
//      * reflects the real DB you're pointed at (e.g. "2526KFUrbanSellur_FA").
//      */
//     private String getCurrentDatabaseName() {
//         try (Connection conn = dataSource.getConnection()) {
//             return conn.getCatalog();
//         } catch (Exception e) {
//             log.warn("Could not determine current database name: {}", e.getMessage());
//             return "Unknown";
//         }
//     }

//     /**
//      * Calculate age in years from a given date to today
//      */
//     private Integer calculateAge(LocalDate fromDate) {
//         if (fromDate == null) {
//             return null;
//         }
//         try {
//             LocalDate today = LocalDate.now();
//             return Period.between(fromDate, today).getYears();
//         } catch (Exception e) {
//             log.warn("Error calculating age from date {}: {}", fromDate, e.getMessage());
//             return null;
//         }
//     }

//     /**
//      * Fetch all federations for dropdown/reference
//      */
//     public List<Federation> getAllFederations() {
//         return federationRepository.findAll();
//     }
// }

package com.consolidation.service;

import com.consolidation.dto.ReportFilterRequest;
import com.consolidation.dto.ReportResponse;
import com.consolidation.dto.ReportRowDto;
import com.consolidation.model.Federation;
import com.consolidation.repository.ClusterRepository;
import com.consolidation.repository.FederationRepository;
import com.consolidation.repository.GrpDetailRepository;
import com.consolidation.repository.MemberRepository;
import com.consolidation.repository.PanchayatRepository;
import com.consolidation.repository.VillageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReportService {

    private final FederationRepository federationRepository;
    private final PanchayatRepository panchayatRepository;
    private final VillageRepository villageRepository;
    private final ClusterRepository clusterRepository;
    private final GrpDetailRepository grpDetailRepository;
    private final MemberRepository memberRepository;
    private final DataSource dataSource;

    /**
     * Generate the Consolidation Baseline report
     */
    public ReportResponse generateReport(ReportFilterRequest filter) {
        log.debug("Generating report with filters: {}", filter);

        try {
            // Resolve the date window from the filter (Month From/To + report generate date)
            LocalDate asOnDate = filter.resolveAsOnDate();
            LocalDate fromDate = filter.resolveFromDate();
            LocalDate toDate = filter.resolveToDate();

            log.debug("Resolved dates -> asOnDate={}, fromDate={}, toDate={}", asOnDate, fromDate, toDate);

            // Fetch all federations from DB
            List<Federation> federations = federationRepository.findAll();

            // Get panchayat and village counts (global counts from DB queries)
            long panchayatCount = panchayatRepository.countPanchayatWithVillage();
            long villageCount = villageRepository.countVillageWherePancodeEqualsVilcode();

            // Get the actual current database/schema name (e.g. "2526KFUrbanSellur_FA")
            String databaseName = getCurrentDatabaseName();

            log.debug("Found {} federations, panchayat count={}, village count={}, db={}",
                    federations.size(), panchayatCount, villageCount, databaseName);

            // Build report rows
            List<ReportRowDto> rows = new ArrayList<>();
            int siNo = 1;

            for (Federation fed : federations) {
                ReportRowDto row = buildReportRow(siNo++, fed, panchayatCount, villageCount,
                        databaseName, asOnDate, fromDate, toDate);
                rows.add(row);
            }

            String generatedAt = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            return ReportResponse.builder()
                    .success(true)
                    .message("Report generated successfully")
                    .appliedFilters(filter)
                    .data(rows)
                    .totalRows(rows.size())
                    .generatedAt(generatedAt)
                    .build();

        } catch (Exception e) {
            log.error("Error generating report: {}", e.getMessage(), e);
            return ReportResponse.builder()
                    .success(false)
                    .message("Error generating report: " + e.getMessage())
                    .data(new ArrayList<>())
                    .totalRows(0)
                    .build();
        }
    }

    /**
     * Build a single report row from a Federation entity, with all
     * cluster / regular-group / defunct-group / member counts calculated
     * live from the database for that federation's fedcode.
     */
    private ReportRowDto buildReportRow(int siNo, Federation fed,
                                         long panchayatCount, long villageCount,
                                         String databaseName,
                                         LocalDate asOnDate, LocalDate fromDate, LocalDate toDate) {

        String fedcode = fed.getFedcode();

        // fedName: use fedname if not null, otherwise use blkname
        String fedName = (fed.getFedname() != null && !fed.getFedname().isBlank())
                ? fed.getFedname()
                : fed.getBlkname();

        // age: calculate from blkdate to today
        Integer age = calculateAge(fed.getBlkdate());

        // folderName: the current database/schema name, e.g. "2526KFUrbanSellur_FA"
        String folderName = databaseName;

        // ---------------- Cluster Details ----------------
        long clusterAsOnMarch = clusterRepository.countAsOnDate(fedcode, asOnDate);
        long clusterAdd = clusterRepository.countAdded(fedcode, fromDate, toDate);
        long clusterDrop = 0; // cluster table has no removal-date column, so Drop is always 0
        long clusterAsOn04 = clusterAsOnMarch + clusterAdd - clusterDrop;

        // ---------------- Regular Group Details ----------------
        long regularAsOnMarch = grpDetailRepository.countRegularAsOnDate(fedcode, asOnDate);
        long regularAdd = grpDetailRepository.countRegularAdded(fedcode, fromDate, toDate);
        long regularDrop = grpDetailRepository.countRegularDropped(fedcode, toDate);
        long regularAsOn04 = regularAsOnMarch + regularAdd - regularDrop;

        // ---------------- Defunct Group Details ----------------
        long defunctAdd = grpDetailRepository.countDefunctAdded(fedcode, fromDate, toDate);
        long defunctMembers = grpDetailRepository.countDefunctGroupMembers(fedcode, asOnDate);

        // ---------------- Member Details (Regular Member) ----------------
        long regularMemberAsOnMarch = memberRepository.countAsOnDate(fedcode, asOnDate);
        long regularMemberAdd = memberRepository.countAdded(fedcode, fromDate, toDate);
        long regularMemberDrop = memberRepository.countDropped(fedcode, toDate);
        long regularMemberAsOn04 = regularMemberAsOnMarch + regularMemberAdd - regularMemberDrop;

        // ---------------- Totals ----------------
        long totalMembers = memberRepository.countTotalMembers(fedcode, asOnDate);
        long lockedMember = memberRepository.countLocked(fedcode, asOnDate);

        return ReportRowDto.builder()
                .siNo(siNo)
                .folderName(folderName)
                .fedCode(fedcode)
                .fedName(fedName)
                .age(age)
                .panchayatCount(panchayatCount)
                .villageCount(villageCount)
                // Cluster columns
                .clusterAsOnMarch((int) clusterAsOnMarch)
                .clusterAdd((int) clusterAdd)
                .clusterDrop((int) clusterDrop)
                .clusterAsOn04((int) clusterAsOn04)
                // Regular Groups
                .regularGroupAsOnMarch((int) regularAsOnMarch)
                .regularGroupAdd((int) regularAdd)
                .regularGroupDrop((int) regularDrop)
                .regularGroupAsOn04((int) regularAsOn04)
                // Defunct Groups (Add, Members)
                .defunctGroupAdd((int) defunctAdd)
                .defunctGroupMembers((int) defunctMembers)
                // Total Members (overall, regular + defunct)
                .totalMembers((int) totalMembers)
                // Regular Member
                .regularMemberAsOnMarch((int) regularMemberAsOnMarch)
                .regularMemberAdd((int) regularMemberAdd)
                .regularMemberDrop((int) regularMemberDrop)
                .regularMemberAsOn04((int) regularMemberAsOn04)
                // Locked Member
                .lockedMember((int) lockedMember)
                // Total Members (second column) - same as totalMembers
                .totalMembersSecond((int) totalMembers)
                .build();
    }

    /**
     * Get the name of the currently connected database/schema.
     * This reads it dynamically from the JDBC connection, so it always
     * reflects the real DB you're pointed at (e.g. "2526KFUrbanSellur_FA").
     */
    private String getCurrentDatabaseName() {
        try (Connection conn = dataSource.getConnection()) {
            return conn.getCatalog();
        } catch (Exception e) {
            log.warn("Could not determine current database name: {}", e.getMessage());
            return "Unknown";
        }
    }

    /**
     * Calculate age in years from a given date to today
     */
    private Integer calculateAge(LocalDate fromDate) {
        if (fromDate == null) {
            return null;
        }
        try {
            LocalDate today = LocalDate.now();
            return Period.between(fromDate, today).getYears();
        } catch (Exception e) {
            log.warn("Error calculating age from date {}: {}", fromDate, e.getMessage());
            return null;
        }
    }

    /**
     * Fetch all federations for dropdown/reference
     */
    public List<Federation> getAllFederations() {
        return federationRepository.findAll();
    }
}


