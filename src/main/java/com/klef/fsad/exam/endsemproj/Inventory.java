package com.klef.fsad.exam.endsemproj;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String description;

    @Temporal(TemporalType.TIMESTAMP) 
    private Date date;

    private String status;

   
    @PrePersist
    protected void onCreate() {
        this.date = new Date();
    }

   
    public int getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Date getDate() { return date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}