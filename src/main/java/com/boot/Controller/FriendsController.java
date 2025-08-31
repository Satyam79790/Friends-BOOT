package com.boot.Controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.boot.Dao.PersistenceLogic;
import com.boot.Repository.FriendsRepo;

@RestController
public class FriendsController {

	@Autowired
	private FriendsRepo obj;
	
	@PostMapping("/post")
	public PersistenceLogic insertAll(@RequestBody PersistenceLogic object) {
		return obj.save(object);
	}
	
	@GetMapping("/get")
	public List<PersistenceLogic> showAll(){
		return obj.findAll(); 
	}
	
	@GetMapping("/find/{id}")
	public Optional<PersistenceLogic> find(@PathVariable int id) {
		return obj.findById(id);
	}
	
	@DeleteMapping("/del/{id}")
	public void delete(@PathVariable int id) {
	    obj.deleteById(id);
	}

	}

	


	

