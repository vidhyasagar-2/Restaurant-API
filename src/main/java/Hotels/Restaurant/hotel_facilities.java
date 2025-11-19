package Hotels.Restaurant;

import jakarta.persistence.*;

@Entity
public class hotel_facilities {
	
	@Id
	
	private int hotel_id;
	
	private String facilityname;
	private String facilityid;
	private String groupname;
	private String groupid;
	
	 public int getHotel_id() {
		return hotel_id;
	}

	 public void setHotel_id(int hotel_id) {
		this.hotel_id = hotel_id;
	}
	public String getFacilityname() {
		return facilityname;
	}
	public void setFacilityname(String facilityname) {
		this.facilityname = facilityname;
	}
	public String getFacilityid() {
		return facilityid;
	}
	public void setFacilityid(String facilityid) {
		this.facilityid = facilityid;
	}
	public String getGroupname() {
		return groupname;
	}
	public void setGroupname(String groupname) {
		this.groupname = groupname;
	}
	public String getGroupid() {
		return groupid;
	}
	public void setGroupid(String groupid) {
		this.groupid = groupid;
	}
	@Override
	public String toString() {
		return "hotel_facilitie [ facilityname=" + facilityname + ", facilityid="
				+ facilityid + ", groupname=" + groupname + ", groupid=" + groupid + "]";
	}
	
	@OneToOne(mappedBy = "facility")
	private hotel_info info;

	public hotel_info getInfo() {
		return info;
	}

	public void setInfo(hotel_info info) {
		this.info = info;
	}
	
	
	
	

}
