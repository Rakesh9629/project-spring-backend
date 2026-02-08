package com.example.Email.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.Email.Entity.ChildEntity;
import com.example.Email.Repo.ChildRepo;

@Service
public class ChildService {
	@Autowired ChildRepo crepo;
	
	public ChildEntity postchild(ChildEntity child) {
		if(child.getParent()!=null) {
			child.getParent().setChild(child);
		}
		return crepo.save(child);
    }
}
