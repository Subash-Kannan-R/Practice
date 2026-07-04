// package com.consolidation.model;

// import jakarta.persistence.*;
// import lombok.Data;
// import lombok.NoArgsConstructor;
// import lombok.AllArgsConstructor;

// @Entity
// @Table(name = "village")
// @Data
// @NoArgsConstructor
// @AllArgsConstructor
// public class Village {

//     @Id
//     @Column(name = "vilcode", length = 10)
//     private String vilcode;

//     @Column(name = "pancode", length = 10)
//     private String pancode;

//     @Column(name = "vilname", length = 100)
//     private String vilname;

//     @Column(name = "vtype")
//     private Integer vtype;

//     @Column(name = "pincode", length = 10)
//     private String pincode;
// }

package com.consolidation.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "village")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Village {

    @Id
    @Column(name = "vilcode", length = 10)
    private String vilcode;

    @Column(name = "pancode", length = 10)
    private String pancode;

    @Column(name = "vilname", length = 100)
    private String vilname;

    @Column(name = "vtype")
    private Integer vtype;

    @Column(name = "pincode", length = 10)
    private String pincode;
}

