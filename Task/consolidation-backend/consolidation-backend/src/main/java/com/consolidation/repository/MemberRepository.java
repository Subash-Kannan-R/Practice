package com.consolidation.repository;

import com.consolidation.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface MemberRepository extends JpaRepository<Member, String> {

    /**
     * "As on <asOnDate>" member count for a federation, regular groups only
     * (members of groups where defGrp = 'N')
     */
    @Query(value = "SELECT COUNT(*) FROM member m " +
            "INNER JOIN grpdetail g ON m.grpcode = g.grpcode " +
            "INNER JOIN cluster c ON g.clucode = c.clucode " +
            "WHERE c.fedcode = :fedcode " +
            "AND g.defGrp = 'N' " +
            "AND m.joindt <= :asOnDate " +
            "AND m.removed = 'N'", nativeQuery = true)
    long countAsOnDate(@Param("fedcode") String fedcode, @Param("asOnDate") LocalDate asOnDate);

    /**
     * Added members within [fromDate, toDate], regular groups only
     */
    @Query(value = "SELECT COUNT(*) FROM member m " +
            "INNER JOIN grpdetail g ON m.grpcode = g.grpcode " +
            "INNER JOIN cluster c ON g.clucode = c.clucode " +
            "WHERE c.fedcode = :fedcode " +
            "AND g.defGrp = 'N' " +
            "AND m.joindt BETWEEN :fromDate AND :toDate", nativeQuery = true)
    long countAdded(@Param("fedcode") String fedcode,
                     @Param("fromDate") LocalDate fromDate,
                     @Param("toDate") LocalDate toDate);

    /**
     * Dropped members within window (removed='Y'), regular groups only
     */
    @Query(value = "SELECT COUNT(*) FROM member m " +
            "INNER JOIN grpdetail g ON m.grpcode = g.grpcode " +
            "INNER JOIN cluster c ON g.clucode = c.clucode " +
            "WHERE c.fedcode = :fedcode " +
            "AND g.defGrp = 'N' " +
            "AND m.removed = 'Y' " +
            "AND m.joindt <= :toDate", nativeQuery = true)
    long countDropped(@Param("fedcode") String fedcode, @Param("toDate") LocalDate toDate);

    /**
     * Total members (all groups, regular + defunct) for a federation, as on date
     */
    @Query(value = "SELECT COUNT(*) FROM member m " +
            "INNER JOIN grpdetail g ON m.grpcode = g.grpcode " +
            "INNER JOIN cluster c ON g.clucode = c.clucode " +
            "WHERE c.fedcode = :fedcode " +
            "AND m.joindt <= :asOnDate " +
            "AND m.removed = 'N'", nativeQuery = true)
    long countTotalMembers(@Param("fedcode") String fedcode, @Param("asOnDate") LocalDate asOnDate);

    /**
     * Locked members count for a federation, as on date
     */
    @Query(value = "SELECT COUNT(*) FROM member m " +
            "INNER JOIN grpdetail g ON m.grpcode = g.grpcode " +
            "INNER JOIN cluster c ON g.clucode = c.clucode " +
            "WHERE c.fedcode = :fedcode " +
            "AND m.locked = 'Y' " +
            "AND m.joindt <= :asOnDate " +
            "AND m.removed = 'N'", nativeQuery = true)
    long countLocked(@Param("fedcode") String fedcode, @Param("asOnDate") LocalDate asOnDate);
}
