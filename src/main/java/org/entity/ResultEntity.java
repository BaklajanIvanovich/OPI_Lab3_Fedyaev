package org.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "results")
public class ResultEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double x;
    private double y;
    private double r;
    private boolean hit;

    private LocalDateTime createdAt;
    private String clientTime;

    public ResultEntity() {}

    public ResultEntity(double x, double y, double r, boolean hit, String clientTime) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.hit = hit;
        this.clientTime = clientTime;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getR() { return r; }
    public boolean isHit() { return hit; }
    public String getClientTime() {return clientTime; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
