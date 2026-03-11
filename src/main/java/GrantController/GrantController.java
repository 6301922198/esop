package GrantController;


import Repository.AppResponseDTO;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigInteger;

@RestController
public class GrantController {

   // @RequestMapping(value = "/uploadGrants/{")
   // public AppResponseDTO

    @RequestMapping(value = "/getGrantById/{planId}")
    public AppResponseDTO getGrantById(@PathVariable("planId")BigInteger planId)
    {
        return null;
    }
    @RequestMapping(value = "/getGrantById/{planId}/grantStatus/{as}")
    public AppResponseDTO getGrantByPlanIdAndGrantStatusAndAllocationStatus(
            @Param("pId") BigInteger planId,
            @Param("gs") String grantStatus,
            @Param("as") String allocationStatus)
    {
        return null;
    }



}
