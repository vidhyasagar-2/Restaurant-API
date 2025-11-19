package Hotels.Restaurant;


import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hotel_info_controller {
	
	@Autowired
	HotelRepository hotelRepository;
    
	@PostMapping("/hotel")
	public String  saveHotelInfo(@RequestBody hotel_info hotel) {
	   
		hotelRepository.save(hotel);
		
		return "ok";
		
	}
	@PostMapping("/hotel/all")
	public ResponseStructure<List<hotel_info>> saveAll(@RequestBody List<hotel_info> hotels) {
		 ResponseStructure<List<hotel_info>> response=new ResponseStructure <List<hotel_info>>();
		  response.setStatusCode(HttpStatus.CREATED.value());
		  response.setMessage("Hotel records saved");
		  response.setData(hotelRepository.saveAll(hotels));
		  return response;
		
	}
	
	@GetMapping("hotel/{id}")
	public ResponseStructure<hotel_info>  findById(@PathVariable int id) {
		
		Optional<hotel_info> os=hotelRepository.findById(id);
		if(os.isPresent()) {
			ResponseStructure<hotel_info> response=new ResponseStructure<hotel_info>();
			  response.setStatusCode(HttpStatus.OK.value());
			  response.setMessage("Hotel record is");
			  response.setData(os.get());
			  return response;
		}
		else {
			ResponseStructure<hotel_info> response=new ResponseStructure<hotel_info>();
			  response.setStatusCode(HttpStatus.NOT_FOUND.value());
			  response.setMessage("Hotel record not found for id");
			  return response;
			  
		}
		
	}
	@PutMapping("/hotel")
	public ResponseStructure<hotel_info> updateBook(@RequestBody hotel_info hotel) {
		if(hotel.getHotel_id()==null) {
			ResponseStructure<hotel_info> response=new ResponseStructure<hotel_info>();//to check whether the object as id
			response.setStatusCode(HttpStatus.ACCEPTED.value());
			response.setMessage("Pass the id in the input");
			return response;
			
		}
		Optional<hotel_info> optional=hotelRepository.findById(hotel.getHotel_id());
		
		if(optional.isPresent()) {
			 ResponseStructure<hotel_info> response=new ResponseStructure<hotel_info>();
			  response.setStatusCode(HttpStatus.CREATED.value());
			  response.setMessage("Hotel record updated");
			  response.setData(hotelRepository.save(hotel));
			  return response;//to check present in db
			
		}
		else {
			ResponseStructure<hotel_info> response=new ResponseStructure<hotel_info>();//to check whether the object is in db
			response.setStatusCode(HttpStatus.ACCEPTED.value());
			response.setMessage("id is not in db");
			return response;
		}
	}
	
	@DeleteMapping("hotel/{id}")
	public ResponseStructure<String>  DeleteByid(@PathVariable int id) {
		
		Optional<hotel_info> os=hotelRepository.findById(id);
		if(os.isPresent()) {
		
			  hotelRepository.delete(os.get());
			  ResponseStructure<String> response=new ResponseStructure<String>();
			  response.setMessage("value deleted");
			  return response;
		}
		else {
			ResponseStructure<String> response=new ResponseStructure<String>();
			  response.setMessage("value not found with id");
			  return response;
			  
		}

}}
 	