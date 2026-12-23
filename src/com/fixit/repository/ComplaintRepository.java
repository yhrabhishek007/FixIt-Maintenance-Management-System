package com.fixit.repository;

import com.fixit.model.Complaint;
import java.util.List;
import java.util.Optional;

public interface ComplaintRepository {
	void save(Complaint complaint);

	Optional<Complaint> findById(String id);

	List<Complaint> findAll();

	void update(Complaint complaint);
}
