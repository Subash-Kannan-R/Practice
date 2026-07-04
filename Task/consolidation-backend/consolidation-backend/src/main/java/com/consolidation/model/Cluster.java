package com.consolidation.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "cluster")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cluster 
{

    @Id
    @Column(name = "clucode", length = 10)
    private String clucode;

    @Column(name = "fedcode", length = 10)
    private String fedcode;

    @Column(name = "cluname", length = 100)
    private String cluname;

    @Column(name = "cludate")
    private LocalDate cludate;

    @Column(name = "removed", length = 1)
    private String removed; // 'Y' or 'N'

    @Column(name = "rcluname", length = 255)
    private String rcluname;
}







