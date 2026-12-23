package com.fixit.repository;

import com.fixit.model.Complaint;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class FileComplaintRepository implements ComplaintRepository {
    private final Path file;
    private final Map<String, Complaint> complaints = new LinkedHashMap<>();

    public FileComplaintRepository(String fileName) {
        this.file = Paths.get(fileName);
        load();
    }
    private void load() {
        if (!Files.exists(file)) return;
        try {
            for (String line : Files.readAllLines(file)) {
                if (!line.isBlank()) {
                    try {
                        Complaint c = Complaint.fromDataLine(line);
                        complaints.put(c.getId(), c);
                    } catch (RuntimeException ex) {
                        System.err.println("Skipped an invalid complaint record in " + file + ".");
                    }
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not read complaint data file.", e);
        }
    }
    private void persist() {
        List<String> lines = new ArrayList<>();
        for (Complaint c : complaints.values()) lines.add(c.toDataLine());
        try {
            Path parent = file.toAbsolutePath().getParent();
            if (parent != null) Files.createDirectories(parent);
            Files.write(file, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new IllegalStateException("Could not save complaint data.", e);
        }
    }
    @Override public void save(Complaint complaint) {
        if (complaints.containsKey(complaint.getId())) throw new IllegalArgumentException("Complaint ID already exists.");
        complaints.put(complaint.getId(), complaint);
        persist();
    }
    @Override public Optional<Complaint> findById(String id) { return Optional.ofNullable(complaints.get(id)); }
    @Override public List<Complaint> findAll() { return new ArrayList<>(complaints.values()); }
    @Override public void update(Complaint complaint) {
        if (!complaints.containsKey(complaint.getId())) throw new IllegalArgumentException("Complaint not found.");
        complaints.put(complaint.getId(), complaint);
        persist();
    }
}
