package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "transport")
public class Transport {

    @Id
    @Column(name = "transport_id", nullable = false, unique = true)
    private String transportId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "transport_date", nullable = false)
    private LocalDate date;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "vehicle_type", length = 50)
    private String vehicleType;

    @Column(name = "driver_name", length = 100)
    private String driverName;

    @Column(name = "source_location", length = 150)
    private String sourceLocation;

    @Column(name = "destination_location", length = 150)
    private String destinationLocation;

    @Column(name = "capacity")
    private Integer capacity;

    public Transport() {}

    public Transport(String transportId, String name, LocalDate date, String status,
                     String vehicleType, String driverName, String sourceLocation,
                     String destinationLocation, Integer capacity) {
        this.transportId = transportId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.vehicleType = vehicleType;
        this.driverName = driverName;
        this.sourceLocation = sourceLocation;
        this.destinationLocation = destinationLocation;
        this.capacity = capacity;
    }

    public String getTransportId() { return transportId; }
    public void setTransportId(String transportId) { this.transportId = transportId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }

    public String getSourceLocation() { return sourceLocation; }
    public void setSourceLocation(String sourceLocation) { this.sourceLocation = sourceLocation; }

    public String getDestinationLocation() { return destinationLocation; }
    public void setDestinationLocation(String destinationLocation) { this.destinationLocation = destinationLocation; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
}
