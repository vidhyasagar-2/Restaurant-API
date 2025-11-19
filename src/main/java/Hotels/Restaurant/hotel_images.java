package Hotels.Restaurant;

import jakarta.persistence.*;

@Entity
public class hotel_images {
	
	@Id

	 private int hotel_id;
	
	 private String category;
	 private String size;
	 private  String providerhref;
	
	
	 public int getHotel_id() {
		return hotel_id;
	}

	 public void setHotel_id(int hotel_id) {
		this.hotel_id = hotel_id;
	}

	 public String getCategory() {
		 return category;
	 }
	 public void setCategory(String category) {
		 this.category = category;
	 }
	 public String getSize() {
		 return size;
	 }
	 public void setSize(String size) {
		 this.size = size;
	 }
	 public String getProviderhref() {
		 return providerhref;
	 }
	 public void setProviderhref(String providerhref) {
		 this.providerhref = providerhref;
	 }
	 @Override
	 public String toString() {
		return "hotel_images [ category=" + category + ", size=" + size + ", providerhref="
				+ providerhref + "]";
	 }
	 
	 @OneToOne(mappedBy = "images")
		private hotel_info info;

		public hotel_info getInfo() {
			return info;
		}

		public void setInfo(hotel_info info) {
			this.info = info;
		}
		
	 
	 
	
	
	

}
