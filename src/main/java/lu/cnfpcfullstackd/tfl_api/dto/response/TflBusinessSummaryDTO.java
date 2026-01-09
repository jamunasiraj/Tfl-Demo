package lu.cnfpcfullstackd.tfl_api.dto.response;

public class TflBusinessSummaryDTO {
    private Long id;
    private String businessName;
    private String businessAddress;

    public TflBusinessSummaryDTO() {
    }

    public TflBusinessSummaryDTO(Long id, String businessName, String businessAddress) {
        this.id = id;
        this.businessName = businessName;
        this.businessAddress = businessAddress;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getBusinessAddress() {
        return businessAddress;
    }

    public void setBusinessAddress(String businessAddress) {
        this.businessAddress = businessAddress;
    }

}
