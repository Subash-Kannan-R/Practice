// package com.consolidation.repository;

// import com.consolidation.model.Cluster;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.data.repository.query.Param;
// import org.springframework.stereotype.Repository;

// import java.time.LocalDate;

// @Repository
// public interface ClusterRepository extends JpaRepository<Cluster, String> {

//     /**
//      * "As on <asOnDate>" cluster count for a federation:
//      * clusters created on/before asOnDate, and not removed
//      * (i.e. either never removed, or removed after asOnDate - meaning
//      * they were still active as of asOnDate).
//      */
//     @Query(value = "SELECT COUNT(*) FROM cluster " +
//             "WHERE fedcode = :fedcode " +
//             "AND cludate <= :asOnDate " +
//             "AND removed = 'N'", nativeQuery = true)
//     long countAsOnDate(@Param("fedcode") String fedcode, @Param("asOnDate") LocalDate asOnDate);

//     /**
//      * Added count: clusters created within [fromDate, toDate]
//      */
//     @Query(value = "SELECT COUNT(*) FROM cluster " +
//             "WHERE fedcode = :fedcode " +
//             "AND cludate BETWEEN :fromDate AND :toDate", nativeQuery = true)
//     long countAdded(@Param("fedcode") String fedcode,
//                      @Param("fromDate") LocalDate fromDate,
//                      @Param("toDate") LocalDate toDate);

//     /**
//      * Dropped count: clusters marked removed = 'Y' that were created
//      * on/before toDate (i.e. existed and got dropped within the window).
//      * Note: cluster table has no explicit "removed date" column, so we
//      * approximate using removed='Y' AND cludate <= toDate.
//      */
//     @Query(value = "SELECT COUNT(*) FROM cluster " +
//             "WHERE fedcode = :fedcode " +
//             "AND removed = 'Y' " +
//             "AND cludate <= :toDate", nativeQuery = true)
//     long countDropped(@Param("fedcode") String fedcode, @Param("toDate") LocalDate toDate);

//     /**
//      * "As on <asOnDate>" total = current active count after Add/Drop window
//      */
//     @Query(value = "SELECT COUNT(*) FROM cluster " +
//             "WHERE fedcode = :fedcode " +
//             "AND cludate <= :asOnDate " +
//             "AND removed = 'N'", nativeQuery = true)
//     long countTotalAsOn(@Param("fedcode") String fedcode, @Param("asOnDate") LocalDate asOnDate);
// }


package com.consolidation.repository;

import com.consolidation.model.Cluster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface ClusterRepository extends JpaRepository<Cluster, String> {

    /**
     * "As on <asOnDate>" cluster count for a federation:
     * clusters created on/before asOnDate, and not removed
     * (i.e. either never removed, or removed after asOnDate - meaning
     * they were still active as of asOnDate).
     */
    @Query(value = "SELECT COUNT(*) FROM cluster " +
            "WHERE fedcode = :fedcode " +
            "AND cludate <= :asOnDate " +
            "AND removed = 'N'", nativeQuery = true)
    long countAsOnDate(@Param("fedcode") String fedcode, @Param("asOnDate") LocalDate asOnDate);

    /**
     * Added count: clusters created within [fromDate, toDate]
     */
    @Query(value = "SELECT COUNT(*) FROM cluster " +
            "WHERE fedcode = :fedcode " +
            "AND cludate BETWEEN :fromDate AND :toDate", nativeQuery = true)
    long countAdded(@Param("fedcode") String fedcode,
                     @Param("fromDate") LocalDate fromDate,
                     @Param("toDate") LocalDate toDate);

    /**
     * "As on <asOnDate>" total = current active count after Add/Drop window
     */
    @Query(value = "SELECT COUNT(*) FROM cluster " +
            "WHERE fedcode = :fedcode " +
            "AND cludate <= :asOnDate " +
            "AND removed = 'N'", nativeQuery = true)
    long countTotalAsOn(@Param("fedcode") String fedcode, @Param("asOnDate") LocalDate asOnDate);
}








