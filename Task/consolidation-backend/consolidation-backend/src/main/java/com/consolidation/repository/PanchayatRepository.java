// package com.consolidation.repository;

// import com.consolidation.model.Panchayat;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.stereotype.Repository;

// @Repository
// public interface PanchayatRepository extends JpaRepository<Panchayat, String> {

//     /**
//      * Count of panchayats joined with village
//      * SELECT count(*) FROM panchayat p INNER JOIN village v ON p.pancode = v.vilcode
//      */
//     @Query(value = "SELECT COUNT(*) FROM panchayat p INNER JOIN village v ON p.pancode = v.vilcode", nativeQuery = true)
//     long countPanchayatWithVillage();
// }

package com.consolidation.repository;

import com.consolidation.model.Panchayat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PanchayatRepository extends JpaRepository<Panchayat, String> {

    /**
     * Count of panchayats joined with village
     * SELECT count(*) FROM panchayat p INNER JOIN village v ON p.pancode = v.vilcode
     */
    @Query(value = "SELECT COUNT(*) FROM panchayat p INNER JOIN village v ON p.pancode = v.vilcode", nativeQuery = true)
    long countPanchayatWithVillage();
}
