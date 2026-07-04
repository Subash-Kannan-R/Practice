// package com.consolidation.model;

// import jakarta.persistence.*;
// import lombok.Data;
// import lombok.NoArgsConstructor;
// import lombok.AllArgsConstructor;

// import java.time.LocalDate;

// @Entity
// @Table(name = "federation")
// @Data
// @NoArgsConstructor
// @AllArgsConstructor
// public class Federation {

//     @Id
//     @Column(name = "fedcode", length = 10)
//     private String fedcode;

//     @Column(name = "regcode")
//     private Integer regcode;

//     @Column(name = "fedname", length = 255)
//     private String fedname;

//     @Column(name = "street1", length = 255)
//     private String street1;

//     @Column(name = "street2", length = 255)
//     private String street2;

//     @Column(name = "stcode")
//     private Integer stcode;

//     @Column(name = "dtcode")
//     private Integer dtcode;

//     @Column(name = "pin", length = 10)
//     private String pin;

//     @Column(name = "phone", length = 20)
//     private String phone;

//     @Column(name = "feddate")
//     private LocalDate feddate;

//     @Column(name = "blkname", length = 100)
//     private String blkname;

//     @Column(name = "blkdate")
//     private LocalDate blkdate;

//     @Column(name = "rfedname", length = 255)
//     private String rfedname;

//     @Column(name = "ctxt")
//     private Integer ctxt;

//     @Column(name = "fa")
//     private Integer fa;

//     @Column(name = "brno")
//     private Integer brno;

//     @Column(name = "t1")
//     private Integer t1;

//     @Column(name = "t2")
//     private Integer t2;

//     @Column(name = "t3")
//     private Integer t3;

//     @Column(name = "t4")
//     private Integer t4;

//     @Column(name = "t5")
//     private Integer t5;

//     @Column(name = "i1")
//     private Integer i1;

//     @Column(name = "i2")
//     private Integer i2;

//     @Column(name = "d1")
//     private Integer d1;

//     @Column(name = "d2")
//     private Integer d2;

//     @Column(name = "dt1")
//     private Integer dt1;

//     @Column(name = "dt2")
//     private Integer dt2;

//     @Column(name = "dti1")
//     private Integer dti1;

//     @Column(name = "dti2")
//     private Integer dti2;

//     @Column(name = "eby", length = 50)
//     private String eby;

//     @Column(name = "etime")
//     private String etime;

//     @Column(name = "uby", length = 50)
//     private String uby;

//     @Column(name = "utime")
//     private String utime;
// }

package com.consolidation.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "federation")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Federation {

    @Id
    @Column(name = "fedcode", length = 10)
    private String fedcode;

    @Column(name = "regcode")
    private Integer regcode;

    @Column(name = "fedname", length = 255)
    private String fedname;

    @Column(name = "street1", length = 255)
    private String street1;

    @Column(name = "street2", length = 255)
    private String street2;

    @Column(name = "stcode")
    private Integer stcode;

    @Column(name = "dtcode")
    private Integer dtcode;

    @Column(name = "pin", length = 10)
    private String pin;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "feddate")
    private LocalDate feddate;

    @Column(name = "blkname", length = 100)
    private String blkname;

    @Column(name = "blkdate")
    private LocalDate blkdate;

    @Column(name = "rfedname", length = 255)
    private String rfedname;

    @Column(name = "ctxt")
    private Integer ctxt;

    @Column(name = "fa")
    private Integer fa;

    @Column(name = "brno")
    private Integer brno;

    @Column(name = "t1")
    private Integer t1;

    @Column(name = "t2")
    private Integer t2;

    @Column(name = "t3")
    private Integer t3;

    @Column(name = "t4")
    private Integer t4;

    @Column(name = "t5")
    private Integer t5;

    @Column(name = "i1")
    private Integer i1;

    @Column(name = "i2")
    private Integer i2;

    @Column(name = "d1")
    private Integer d1;

    @Column(name = "d2")
    private Integer d2;

    @Column(name = "dt1")
    private Integer dt1;

    @Column(name = "dt2")
    private Integer dt2;

    @Column(name = "dti1")
    private Integer dti1;

    @Column(name = "dti2")
    private Integer dti2;

    @Column(name = "eby", length = 50)
    private String eby;

    @Column(name = "etime")
    private String etime;

    @Column(name = "uby", length = 50)
    private String uby;

    @Column(name = "utime")
    private String utime;
}

