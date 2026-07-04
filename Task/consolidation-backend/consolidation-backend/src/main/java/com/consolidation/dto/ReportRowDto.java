// package com.consolidation.dto;

// import lombok.Data;
// import lombok.Builder;
// import lombok.NoArgsConstructor;
// import lombok.AllArgsConstructor;

// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// public class ReportRowDto {

//     // Basic identifiers
//     private Integer siNo;
//     private String folderName;       // database name
//     private String fedCode;          // from federation.fedcode
//     private String fedName;          // federation.fedname, if null show blkname

//     // Age: calculated from federation.blkdate to current date (in years)
//     private Integer age;

//     // Counts from DB queries
//     private Long panchayatCount;
//     private Long villageCount;

//     // Cluster columns (As on March, Add, Drop, As on 04) - show 0
//     private Integer clusterAsOnMarch;
//     private Integer clusterAdd;
//     private Integer clusterDrop;
//     private Integer clusterAsOn04;

//     // Regular Groups (As on March, Add, Drop, As on 04) - show 0
//     private Integer regularGroupAsOnMarch;
//     private Integer regularGroupAdd;
//     private Integer regularGroupDrop;
//     private Integer regularGroupAsOn04;

//     // Defunct Groups (Add, Members) - show null
//     private Integer defunctGroupAdd;
//     private Integer defunctGroupMembers;

//     // Total Members - show 0
//     private Integer totalMembers;

//     // Regular Member (As on March, Add, Drop, As on 04) - show null
//     private Integer regularMemberAsOnMarch;
//     private Integer regularMemberAdd;
//     private Integer regularMemberDrop;
//     private Integer regularMemberAsOn04;

//     // Locked Member - show null
//     private Integer lockedMember;

//     // Total Members (second) - show null
//     private Integer totalMembersSecond;
// }

package com.consolidation.dto;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportRowDto {

    // Basic identifiers
    private Integer siNo;
    private String folderName;       // database name
    private String fedCode;          // from federation.fedcode
    private String fedName;          // federation.fedname, if null show blkname

    // Age: calculated from federation.blkdate to current date (in years)
    private Integer age;

    // Counts from DB queries
    private Long panchayatCount;
    private Long villageCount;

    // Cluster columns (As on March, Add, Drop, As on 04) - show 0
    private Integer clusterAsOnMarch;
    private Integer clusterAdd;
    private Integer clusterDrop;
    private Integer clusterAsOn04;

    // Regular Groups (As on March, Add, Drop, As on 04) - show 0
    private Integer regularGroupAsOnMarch;
    private Integer regularGroupAdd;
    private Integer regularGroupDrop;
    private Integer regularGroupAsOn04;

    // Defunct Groups (Add, Members) - show null
    private Integer defunctGroupAdd;
    private Integer defunctGroupMembers;

    // Total Members - show 0
    private Integer totalMembers;

    // Regular Member (As on March, Add, Drop, As on 04) - show null
    private Integer regularMemberAsOnMarch;
    private Integer regularMemberAdd;
    private Integer regularMemberDrop;
    private Integer regularMemberAsOn04;

    // Locked Member - show null
    private Integer lockedMember;

    // Total Members (second) - show null
    private Integer totalMembersSecond;
}



