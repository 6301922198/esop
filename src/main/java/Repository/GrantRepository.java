package Repository;

import Entity.GrantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;
import java.math.BigInteger;
import java.util.List;

public interface GrantRepository extends JpaRepository<GrantEntity, BigInteger> {

    // ✅ Get by PlanId
    @Query("FROM GrantEntity g WHERE g.planId = :planId")
    List<GrantEntity> getGrantEntityByPlanId(
            @Param("planId") BigInteger planId
    );


    // ✅ Get by PlanId + GrantStatus + AllocationStatus
    @Query("FROM GrantEntity g WHERE g.planId = :pId AND g.grantStatus = :gs AND g.allocationStatus = :as")
    List<GrantEntity> getGrantByPlanIdAndGrantStatusAndAllocationStatus(
            @Param("pId") BigInteger planId,
            @Param("gs") String grantStatus,
            @Param("as") String allocationStatus
    );



    @Transactional
    @Modifying
    @Query("UPDATE GrantEntity g SET g.grantStatus = :gs, g.grantDate = :gd WHERE g.altKey IN :altKeyList")
    int updateGrantStatusAndGrantDateByAltKey(
            @Param("gs") String grantStatus,
            @Param("gd") String grantDate,
            @Param("altKeys") List<BigInteger> altKeyList
    );
}


