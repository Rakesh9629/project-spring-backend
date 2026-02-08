package com.example.Email.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Email.Entity.ParentEntity;
import com.example.Email.Repo.ParentRepo;

@Service
public class ParentService {
	@Autowired ParentRepo repo;
	public ParentEntity savedata(ParentEntity parent) {
		return repo.save(parent);
		
	}	
	public ParentEntity postparent(ParentEntity parent) {
			if(parent.getChild()!=null) {
				parent.getChild().setParent(parent);
			}
			return repo.save(parent);
	    }
	

}
