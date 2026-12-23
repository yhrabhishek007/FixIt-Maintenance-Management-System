package com.fixit.model;

import java.time.LocalDateTime;

public class Complaint {
    private final String id;
    private final String userId;
    private final String category;
    private final String description;
    private final Priority priority;
    private LocalDateTime createdAt;
    private ComplaintStatus status;
    private String technicianId;
    private String resolutionRemarks;

    public Complaint(String id, String userId, String category, String description, Priority priority) {
        this.id = id;
        this.userId = userId;
        this.category = category;
        this.description = description;
        this.priority = priority;
        this.createdAt = LocalDateTime.now();
        this.status = ComplaintStatus.PENDING;
        this.technicianId = "-";
        this.resolutionRemarks = "-";
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public Priority getPriority() { return priority; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public ComplaintStatus getStatus() { return status; }
    public void setStatus(ComplaintStatus status) { this.status = status; }
    public String getTechnicianId() { return technicianId; }
    public void setTechnicianId(String technicianId) { this.technicianId = technicianId; }
    public String getResolutionRemarks() { return resolutionRemarks; }
    public void setResolutionRemarks(String resolutionRemarks) { this.resolutionRemarks = resolutionRemarks; }

    public String toDataLine() {
        return String.join("|", clean(id), clean(userId), clean(category), clean(description), priority.name(),
                createdAt.toString(), status.name(), clean(technicianId), clean(resolutionRemarks));
    }
    private static String clean(String value) { return value.replace('|', '/').replace('\n', ' '); }
    public static Complaint fromDataLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length != 9) throw new IllegalArgumentException("Invalid complaint record");
        Complaint c = new Complaint(p[0], p[1], p[2], p[3], Priority.valueOf(p[4]));
        c.status = ComplaintStatus.valueOf(p[6]);
        c.technicianId = p[7];
        c.resolutionRemarks = p[8];
        c.createdAt = LocalDateTime.parse(p[5]);
        return c;
    }

}
