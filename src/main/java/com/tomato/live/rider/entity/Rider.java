package com.tomato.live.rider.entity;

import com.tomato.live.user.entity.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "riders")
public class Rider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @Column(name = "phone", nullable = false, length = 20, unique = true)
    private String phone;

    @Column(name = "capacity", nullable = false)
    private short capacity = 1;

    @Enumerated(EnumType.STRING)
    @Column(name = "availability_status", nullable = false, length = 20)
    private RiderAvailabilityStatus availabilityStatus = RiderAvailabilityStatus.OFFLINE;

    protected Rider() {
        // Required by JPA
    }

    public Rider(User user, String fullName, String phone, short capacity) {
        this.user = user;
        this.fullName = fullName;
        this.phone = phone;
        this.capacity = capacity;
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public short getCapacity() { return capacity; }
    public RiderAvailabilityStatus getAvailabilityStatus() { return availabilityStatus; }

    public void markAvailable() {
        this.availabilityStatus = RiderAvailabilityStatus.AVAILABLE;
    }

    public void markBusy() {
        this.availabilityStatus = RiderAvailabilityStatus.BUSY;
    }

    public void markOffline() {
        this.availabilityStatus = RiderAvailabilityStatus.OFFLINE;
    }
}
