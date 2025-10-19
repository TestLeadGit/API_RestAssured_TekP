package POJO_Utility;
import java.util.List;

public class SupplierForm {
    private String companyName;
    private String province;
    private String cityMunicipality;
    private long phoneNumber;
    
    public SupplierForm() {}

    public SupplierForm(String companyName, String province, String cityMunicipality, long i) {
		super();
		this.companyName = companyName;
		this.province = province;
		this.cityMunicipality = cityMunicipality;
		this.phoneNumber = i;
	}
	// Getters and Setters
    public String getCompanyName() {
        return companyName;
    }
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getProvince() {
        return province;
    }
    public void setProvince(String province) {
        this.province = province;
    }

    public String getCityMunicipality() {
        return cityMunicipality;
    }
    public void setCityMunicipality(String cityMunicipality) {
        this.cityMunicipality = cityMunicipality;
    }

    public long getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
