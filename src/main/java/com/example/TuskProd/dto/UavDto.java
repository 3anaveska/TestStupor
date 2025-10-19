package com.example.TuskProd.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UavDto {
    @NotBlank
    private String model;

    @Min(0)
    private double speed;

    @Min(0)
    private double altitude;

    @NotNull
    private Coordinates coordinates;

    @NotBlank
    private String detectionDevice;

    public UavDto(String model, double speed, double altitude, Coordinates coordinate, String detectionDevice) {
        this.model = model;
        this.speed = speed;
        this.altitude = altitude;
        this.coordinates = coordinate;
        this.detectionDevice = detectionDevice;
    }

    public String getModel() {
        return model;
    }

    public double getSpeed() {
        return speed;
    }

    public double getAltitude() {
        return altitude;
    }

    public Coordinates getCoordinates() { return coordinates; }

    public String getDetectionDevice() {
        return detectionDevice;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public void setAltitude(double altitude) {
        this.altitude = altitude;
    }

    public void setCoordinates(Coordinates coordinates) { this.coordinates = coordinates; }

    public void setDetectionDevice(String detectionDevice) {
        this.detectionDevice = detectionDevice;
    }

    public static class Coordinates {
        private double latitude;
        private double longitude;

        public Coordinates(double latitude, double longitude) {
            this.latitude = latitude;
            this.longitude = longitude;
        }

        public double getLatitude() {
            return latitude;
        }

        public double getLongitude() {
            return longitude;
        }

        public void setLatitude(double latitude) {
            this.latitude = latitude;
        }

        public void setLongitude(double longitude) {
            this.longitude = longitude;
        }
    }
}
