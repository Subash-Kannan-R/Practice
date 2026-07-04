package com.consolidation.repository;

import com.consolidation.model.GrpDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface GrpDetailRepository extends JpaRepository<GrpDetail, String> {

    // ===================== REGULAR GROUPS (defGrp = 'N') =====================

    @Query(value = "SELECT COUNT(*) FROM grpdetail g " +
            "INNER JOIN cluster c ON g.clucode = c.clucode " +
            "WHERE c.fedcode = :fedcode " +
            "AND g.defGrp = 'N' " +
            "AND g.gdof <= :asOnDate " +
            "AND g.removed = 'N'", nativeQuery = true)
    long countRegularAsOnDate(@Param("fedcode") String fedcode, @Param("asOnDate") LocalDate asOnDate);

    @Query(value = "SELECT COUNT(*) FROM grpdetail g " +
            "INNER JOIN cluster c ON g.clucode = c.clucode " +
            "WHERE c.fedcode = :fedcode " +
            "AND g.defGrp = 'N' " +
            "AND g.gdof BETWEEN :fromDate AND :toDate", nativeQuery = true)
    long countRegularAdded(@Param("fedcode") String fedcode,
                            @Param("fromDate") LocalDate fromDate,
                            @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT COUNT(*) FROM grpdetail g " +
            "INNER JOIN cluster c ON g.clucode = c.clucode " +
            "WHERE c.fedcode = :fedcode " +
            "AND g.defGrp = 'N' " +
            "AND g.removed = 'Y' " +
            "AND g.gdof <= :toDate", nativeQuery = true)
    long countRegularDropped(@Param("fedcode") String fedcode, @Param("toDate") LocalDate toDate);

    // ===================== DEFUNCT GROUPS (defGrp = 'Y') =====================

    @Query(value = "SELECT COUNT(*) FROM grpdetail g " +
            "INNER JOIN cluster c ON g.clucode = c.clucode " +
            "WHERE c.fedcode = :fedcode " +
            "AND g.defGrp = 'Y' " +
            "AND g.gdof <= :asOnDate " +
            "AND g.removed = 'N'", nativeQuery = true)
    long countDefunctAsOnDate(@Param("fedcode") String fedcode, @Param("asOnDate") LocalDate asOnDate);

    @Query(value = "SELECT COUNT(*) FROM grpdetail g " +
            "INNER JOIN cluster c ON g.clucode = c.clucode " +
            "WHERE c.fedcode = :fedcode " +
            "AND g.defGrp = 'Y' " +
            "AND g.gdof BETWEEN :fromDate AND :toDate", nativeQuery = true)
    long countDefunctAdded(@Param("fedcode") String fedcode,
                            @Param("fromDate") LocalDate fromDate,
                            @Param("toDate") LocalDate toDate);

    @Query(value = "SELECT COUNT(*) FROM grpdetail g " +
            "INNER JOIN cluster c ON g.clucode = c.clucode " +
            "WHERE c.fedcode = :fedcode " +
            "AND g.defGrp = 'Y' " +
            "AND g.removed = 'Y' " +
            "AND g.gdof <= :toDate", nativeQuery = true)
    long countDefunctDropped(@Param("fedcode") String fedcode, @Param("toDate") LocalDate toDate);

    /**
     * Defunct group "Members" total - total members belonging to defunct groups
     * for this federation, as of the report's "as on" date.
     */
    @Query(value = "SELECT COUNT(*) FROM member m " +
            "INNER JOIN grpdetail g ON m.grpcode = g.grpcode " +
            "INNER JOIN cluster c ON g.clucode = c.clucode " +
            "WHERE c.fedcode = :fedcode " +
            "AND g.defGrp = 'Y' " +
            "AND m.joindt <= :asOnDate " +
            "AND m.removed = 'N'", nativeQuery = true)
    long countDefunctGroupMembers(@Param("fedcode") String fedcode, @Param("asOnDate") LocalDate asOnDate);
}




