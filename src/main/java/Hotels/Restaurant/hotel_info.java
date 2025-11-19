package Hotels.Restaurant;

import jakarta.persistence.*;

@Entity
public class hotel_info {
	
	@Id
	private Integer hotel_id;
	
	private String hotelname;
	private  String thumbnail;
	private String providerfamily;
	private String propertytype;
	private Double rating;
	
	
	
	@JoinColumn
	@OneToOne(cascade = CascadeType.ALL)
	private  hotel_contact_info  contact_info;
	
	@JoinColumn
	@OneToOne(cascade = CascadeType.ALL)
	private  hotel_facilities facility;
	
	@JoinColumn
	@OneToOne(cascade = CascadeType.ALL)
	private hotel_images images;
	
	@JoinColumn
	@OneToOne(cascade = CascadeType.ALL)
	private hotel_room_info room_info;
	
	
	
	
	public Integer getHotel_id() {
		return hotel_id;
	}
	
	public void setHotel_id(Integer hotel_id) {
		this.hotel_id = hotel_id;
	}

	public String getHotelname() {
		return hotelname;
	}
	public void setHotelname(String hotelname) {
		this.hotelname = hotelname;
	}
	public String getThumbnail() {
		return thumbnail;
	}
	public void setThumbnail(String thumbnail) {
		this.thumbnail = thumbnail;
	}
	public hotel_contact_info getContact_info() {
		return contact_info;
	}

	public void setContact_info(hotel_contact_info contact_info) {
		this.contact_info = contact_info;
	}

	public hotel_facilities getFacility() {
		return facility;
	}

	public void setFacility(hotel_facilities facility) {
		this.facility = facility;
	}

	public hotel_images getImages() {
		return images;
	}

	public void setImages(hotel_images images) {
		this.images = images;
	}

	public hotel_room_info getRoom_info() {
		return room_info;
	}

	public void setRoom_info(hotel_room_info room_info) {
		this.room_info = room_info;
	}

	public String getProviderfamily() {
		return providerfamily;
	}
	public void setProviderfamily(String providerfamily) {
		this.providerfamily = providerfamily;
	}
	public String getPropertytype() {
		return propertytype;
	}
	public void setPropertytype(String propertytype) {
		this.propertytype = propertytype;
	}
	public Double getRating() {
		return rating;
	}
	public void setRating(Double rating) {
		this.rating = rating;
	}

	


	@Override
	public String toString() {
		return "hotel_info [hotel_id=" + hotel_id + ", hotelname=" + hotelname + ", thumbnail=" + thumbnail
				+ ", providerfamily=" + providerfamily + ", propertytype=" + propertytype + ", rating=" + rating + "]";
	}
	
	
	

}
