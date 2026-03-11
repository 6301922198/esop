package Service;

import Repository.AppResponseDTO;
import DTO.GrantDTO;

import java.math.BigInteger;
import java.util.List;

public interface GrantService {

    public AppResponseDTO prcessUploadGrant(List<GrantDTO> grantDTOList);
    public AppResponseDTO processGetGrants();
    public AppResponseDTO processGetGrantById(BigInteger altKey);

    public AppResponseDTO getGrantByPlanIdAndGrantStatusAndAllocationStatus(BigInteger planId,String GrantStatus,String allocationStatus);

    public AppResponseDTO processApproveGrants(List<BigInteger> altKeyList);
    public AppResponseDTO processAcceptedGrants(List<BigInteger> altKeyList);

}
