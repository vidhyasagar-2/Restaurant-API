package Hotels.Restaurant;

import jakarta.persistence.*;

@Entity
public class hotel_contact_info {
	
	@Id
	private  int hotel_id;
	
	private  String  address1;
	private String city;
	private String citycode;
	private String country;
	private String countrycode;
	private String postalcode;
	private String statecode;
	private String phones;
	private String email;
	private String fax;
	
	 public int getHotel_id() {
		return hotel_id;
	}

	 public void setHotel_id(int hotel_id) {
		this.hotel_id = hotel_id;
	}
	public String getAddress1() {
		return address1;
	}
	public void setAddress1(String address1) {
		this.address1 = address1;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getCitycode() {
		return citycode;
	}
	public void setCitycode(String citycode) {
		this.citycode = citycode;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getCountrycode() {
		return countrycode;
	}
	public void setCountrycode(String countrycode) {
		this.countrycode = countrycode;
	}
	public String getPostalcode() {
		return postalcode;
	}
	public void setPostalcode(String postalcode) {
		this.postalcode = postalcode;
	}
	public String getStatecode() {
		return statecode;
	}
	public void setStatecode(String statecode) {
		this.statecode = statecode;
	}
	public String getPhones() {
		return phones;
	}
	public void setPhones(String phones) {
		this.phones = phones;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getFax() {
		return fax;
	}
	public void setFax(String fax) {
		this.fax = fax;
	}
	@Override
	public String toString() {
		return "hotel_contact_info ["+" address1=" + address1 + ", city=" + city + ", citycode="
				+ citycode + ", country=" + country + ", countrycode=" + countrycode + ", postalcode=" + postalcode
				+ ", statecode=" + statecode + ", phones=" + phones + ", email=" + email + ", fax=" + fax + "]";
	}
	
	@OneToOne(mappedBy = "contact_info")
	private hotel_info info;

	public hotel_info getInfo() {
		return info;
	}

	public void setInfo(hotel_info info) {
		this.info = info;
	}
	
	
	
	
	

}
