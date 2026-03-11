package Service;

import Repository.AppResponseDTO;
import DTO.GrantDTO;
import Entity.GrantEntity;
import Repository.GrantRepository;


import javax.xml.crypto.Data;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public class GrantServiceImpl implements GrantService{

    private GrantRepository grantRepository;
    @Override
    public AppResponseDTO prcessUploadGrant(List<GrantDTO> grantDTOList) {
        AppResponseDTO appResponseDTO=null;
        try {
            List<GrantEntity> entityList = new ArrayList<>();

            for (GrantDTO dto : grantDTOList) {
                GrantEntity entity = new GrantEntity();

                // set values from DTO to Entity
                entity.setAltKey(dto.getAltKey());
                entity.setPlanId(dto.getPlanId());
                entity.setGrantStatus(dto.getGrantStatus());
                entity.setAllocationStatus(dto.getAllocationStatus());

                entityList.add(entity);
            }

            grantRepository.saveAll(entityList);

            appResponseDTO = new AppResponseDTO("200", "SUCCESS",
                    "Grants uploaded successfully", entityList);

        } catch (Exception exception) {

            appResponseDTO = new AppResponseDTO("500", "ERROR",
                    exception.getMessage(), null);
        }

        return appResponseDTO;
    }
    @Override
    public AppResponseDTO processGetGrants() {
        AppResponseDTO appResponseDTO = null;

        try {
            List<GrantEntity> grantEntityList = grantRepository.findAll();

            appResponseDTO = new AppResponseDTO("200", "SUCCESS",
                    null, grantEntityList);

        } catch (Exception exception) {

            appResponseDTO = new AppResponseDTO("500", "ERROR",
                    exception.getMessage(), null);
        }

        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processGetGrantById(BigInteger altKey) {
        AppResponseDTO appResponseDTO = null;

        try {
            Optional<GrantEntity> optionalGrant =
                    grantRepository.findById(altKey);

            if (optionalGrant.isPresent()) {
                appResponseDTO = new AppResponseDTO("200", "SUCCESS",
                        null, optionalGrant.get());
            } else {
                appResponseDTO = new AppResponseDTO("404", "NOT_FOUND",
                        "Grant not found", null);
            }
        } catch (Exception exception) {
            appResponseDTO = new AppResponseDTO("500", "ERROR",
                    exception.getMessage(), null);
        }

        return appResponseDTO;
    }
        }

    @Override
    public AppResponseDTO getGrantByPlanIdAndGrantStatusAndAllocationStatus(BigInteger planId, String GrantStatus, String allocationStatus) {
        AppResponseDTO appResponseDTO=null;
        try
        {
            List<GrantEntity> grantEntityList=grantRepository.getGrantByPlanIdAndGrantStatusAndAllocationStatus(planId,GrantStatus ,allocationStatus);
            appResponseDTO=new AppResponseDTO("200","SUCCESS",null,grantEntityList)
        }catch (Exception exception)
        {
            appResponseDTO=new AppResponseDTO("500","ERROR",exception.getMessage(),null)
        }

        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processApproveGrants(List<BigInteger> altKeyList) {
    AppResponseDTO appResponseDTO=null;
    try
    {
        grantRepository.updateGrantStatusByAltKey("APPROVED",new Date(),altKeyList);
        appResponseDTO=new AppResponseDTO("200","null","SUCCESS",null);
    }
    catch (Exception exception)
    {
        appResponseDTO=new AppResponseDTO("500",exception.getMessage(),"ERROR",null);
    }
    return appResponseDTO;

}

@Override
public AppResponseDTO processAcceptGrants(List<BigInteger> altKeyList)
{
    AppResponseDTO appResponseDTO=null;
    try
    {
        grantRepository.updateGrantStatusByAltKey("YES",new Date(),altKeyList);
        appResponseDTO=new AppResponseDTO("200","null","SUCCESS",null);
    }
    catch (Exception exception)
    {
        appResponseDTO=new AppResponseDTO("500",exception.getMessage(),"ERROR",null);
    }
    return appResponseDTO;
}
