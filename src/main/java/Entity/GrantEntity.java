package Entity;

import DTO.GrantDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigInteger;
import java.util.Date;

@Data
@Entity
@Table(name = "grant_master")

public class GrantEntity {
    @Id
    @Column(name = "alt_Key")
    private BigInteger altkey;

    @Column(name = "emp_id")
    private BigInteger empId;

    @Column(name = "grant_number")
    private long grantNumber;

    @Column(name = "grant_date")
    private Date grantDate;

    @Column(name = "grant_price")
    private double grantPrice;

    //@Column(columnDefinition = "DEFAULT 'PENDING'")

    private String grantStatus = "PENDING";

    private String allocationStatus = "PENDING";

    @Column(name = "is_accepted")
    private String isAccepted = "NO";

    @Column(name = "accepted_date")
    private Date acceptedDate;

    @Column(name = "frequency")
    private long frequency;

    @Column(name = "plan_id")
    private BigInteger grantplanId;

    @Column(name = "created_date")
    private Date createdDate = new Date();

    @Column(name = "modifies_date")
    private Date modifiedDate;

    GrantEntity(GrantDTO grantDTO) {
        this.grantPrice=grantDTO.getGrantPrice();
        this.grantNumber=grantDTO.getGrantNumber();
        this.grantFrequency=grantDTO.getGrantFrequency();
        this.grantplanId=grantDTO.getPlanId();
        this.grantEmpId=grantDTO.getEmpId();
    }

}

}
