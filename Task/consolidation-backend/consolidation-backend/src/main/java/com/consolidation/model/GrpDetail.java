package com.consolidation.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "grpdetail")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GrpDetail {

    @Id
    @Column(name = "grpcode", length = 10)
    private String grpcode;

    @Column(name = "clucode", length = 10)
    private String clucode;

    @Column(name = "grpname", length = 100)
    private String grpname;

    @Column(name = "gdof")
    private LocalDate gdof; // group date of formation

    @Column(name = "removed", length = 1)
    private String removed; // 'Y' or 'N'

    @Column(name = "defGrp", length = 1)
    private String defGrp; // 'Y' = defunct, 'N' = regular (per "GroupMeans")
}


