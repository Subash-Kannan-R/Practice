// package com.consolidation.repository;

// import com.consolidation.model.Village;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.stereotype.Repository;

// @Repository
// public interface VillageRepository extends JpaRepository<Village, String> {

//     /**
//      * Count villages where pancode = vilcode
//      * SELECT count(*) FROM village WHERE pancode = vilcode
//      */
//     @Query(value = "SELECT COUNT(*) FROM village WHERE pancode = vilcode", nativeQuery = true)
//     long countVillageWherePancodeEqualsVilcode();
// }

package com.consolidation.repository;

import com.consolidation.model.Village;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface VillageRepository extends JpaRepository<Village, String> {

    /**
     * Count villages where pancode = vilcode
     * SELECT count(*) FROM village WHERE pancode = vilcode
     */
    @Query(value = "SELECT COUNT(*) FROM village WHERE pancode = vilcode", nativeQuery = true)
    long countVillageWherePancodeEqualsVilcode();
}





