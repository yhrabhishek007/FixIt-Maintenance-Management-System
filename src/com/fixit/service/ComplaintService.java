package com.fixit.service;

import com.fixit.model.*;
import com.fixit.repository.ComplaintRepository;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class ComplaintService {
    private final ComplaintRepository repository;
    private final AtomicInteger nextId;

    public ComplaintService(ComplaintRepository repository) {
        this.repository = repository;
        int max = repository.findAll().stream().map(Complaint::getId)
                .filter(id -> id.startsWith("FIX"))
                .map(id -> id.substring(3)).mapToInt(n -> { try { return Integer.parseInt(n); } catch (NumberFormatException e) { return 100; } })
                .max().orElse(100);
        this.nextId = new AtomicInteger(max + 1);
    }
    public Complaint submit(String userId, String category, String description, Priority priority) {
        if (category == null || category.isBlank() || description == null || description.isBlank())
            throw new IllegalArgumentException("Category and description are required.");
        Complaint c = new Complaint("FIX" + nextId.getAndIncrement(), userId, category, description, priority);
        repository.save(c);
        return c;
    }
    public List<Complaint> getAll() { return repository.findAll(); }
    public List<Complaint> getByUser(String userId) {
        return repository.findAll().stream().filter(c -> c.getUserId().equals(userId)).collect(Collectors.toList());
    }
    public List<Complaint> getByTechnician(String technicianId) {
        return repository.findAll().stream().filter(c -> c.getTechnicianId().equals(technicianId)).collect(Collectors.toList());
    }
    public Optional<Complaint> find(String id) { return repository.findById(id); }
    public void assign(String complaintId, String technicianId) {
        Complaint c = require(complaintId);
        if (c.getStatus() == ComplaintStatus.RESOLVED) throw new IllegalStateException("Resolved complaints cannot be reassigned.");
        c.setTechnicianId(technicianId);
        c.setStatus(ComplaintStatus.ASSIGNED);
        repository.update(c);
    }
    public void updateStatus(String complaintId, ComplaintStatus status, String remarks) {
        Complaint c = require(complaintId);
        if (c.getTechnicianId().equals("-")) throw new IllegalStateException("Assign a technician before updating status.");
        if (c.getStatus() == ComplaintStatus.RESOLVED) throw new IllegalStateException("This complaint is already resolved.");
        if (status == ComplaintStatus.PENDING || status == ComplaintStatus.ASSIGNED)
            throw new IllegalArgumentException("Choose IN_PROGRESS or RESOLVED.");
        c.setStatus(status);
        if (status == ComplaintStatus.RESOLVED) {
            if (remarks == null || remarks.isBlank()) throw new IllegalArgumentException("Resolution remarks are required.");
            c.setResolutionRemarks(remarks);
        }
        repository.update(c);
    }
    private Complaint require(String id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Complaint not found."));
    }
    public long count(ComplaintStatus status) {
        return repository.findAll().stream().filter(c -> c.getStatus() == status).count();
    }
}
