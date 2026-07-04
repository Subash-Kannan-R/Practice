// package com.consolidation.model;

// import jakarta.persistence.*;
// import lombok.Data;
// import lombok.NoArgsConstructor;
// import lombok.AllArgsConstructor;

// @Entity
// @Table(name = "panchayat")
// @Data
// @NoArgsConstructor
// @AllArgsConstructor
// public class Panchayat {

//     @Id
//     @Column(name = "pancode", length = 10)
//     private String pancode;

//     @Column(name = "unicode", length = 10)
//     private String unicode;

//     @Column(name = "panname", length = 100)
//     private String panname;

//     @Column(name = "ptype")
//     private Integer ptype;
// }

package com.consolidation.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "panchayat")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Panchayat {

    @Id
    @Column(name = "pancode", length = 10)
    private String pancode;

    @Column(name = "unicode", length = 10)
    private String unicode;

    @Column(name = "panname", length = 100)
    private String panname;

    @Column(name = "ptype")
    private Integer ptype;
}
