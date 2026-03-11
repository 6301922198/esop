package DTO;


import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigInteger;
@Data
@AllArgsConstructor
public class GrantDTO {
    private BigInteger altKey;
    private BigInteger EmpId;
    private Long grantNumber;
    private Double GrantPrice;
    private String grantStatus;
    private String allocationStatus;
}
