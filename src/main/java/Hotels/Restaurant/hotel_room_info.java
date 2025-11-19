package Hotels.Restaurant;

import jakarta.persistence.*;

@Entity
public class hotel_room_info {
	
	@Id

	private int hotel_id;
	
	private String roomid;
	private String roomtype;
	private String maxguestallowed;
	private String maxadultallowed;
	private String maxchildrenallowed;
	private String roomrate;
	
	 public int getHotel_id() {
		return hotel_id;
	}

	 public void setHotel_id(int hotel_id) {
		this.hotel_id = hotel_id;
	}
	public String getRoomid() {
		return roomid;
	}
	public void setRoomid(String roomid) {
		this.roomid = roomid;
	}
	public String getRoomtype() {
		return roomtype;
	}
	public void setRoomtype(String roomtype) {
		this.roomtype = roomtype;
	}
	public String getMaxguestallowed() {
		return maxguestallowed;
	}
	public void setMaxguestallowed(String maxguestallowed) {
		this.maxguestallowed = maxguestallowed;
	}
	public String getMaxadultallowed() {
		return maxadultallowed;
	}
	public void setMaxadultallowed(String maxadultallowed) {
		this.maxadultallowed = maxadultallowed;
	}
	public String getMaxchildrenallowed() {
		return maxchildrenallowed;
	}
	public void setMaxchildrenallowed(String maxchildrenallowed) {
		this.maxchildrenallowed = maxchildrenallowed;
	}
	public String getRoomrate() {
		return roomrate;
	}
	public void setRoomrate(String roomrate) {
		this.roomrate = roomrate;
	}
	@Override
	public String toString() {
		return "hotel_room_info "+"[ roomid=" + roomid + ", roomtype=" + roomtype
				+ ", maxguestallowed=" + maxguestallowed + ", maxadultallowed=" + maxadultallowed
				+ ", maxchildrenallowed=" + maxchildrenallowed + ", roomrate=" + roomrate + "]";
	}
	@OneToOne(mappedBy = "room_info")
	private hotel_info info;

	public hotel_info getInfo() {
		return info;
	}

	public void setInfo(hotel_info info) {
		this.info = info;
	}
	
	

}
