package com.consolidation.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "member")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Member {

    @Id
    @Column(name = "memcode", length = 15)
    private String memcode;

    @Column(name = "grpcode", length = 10)
    private String grpcode;

    @Column(name = "memname", length = 100)
    private String memname;

    @Column(name = "joindt")
    private LocalDate joindt;

    @Column(name = "removed", length = 1)
    private String removed; // 'Y' or 'N'

    @Column(name = "locked", length = 1)
    private String locked; // 'Y' or 'N'
}



